package org.example;

import org.example.model.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;

/**
 * Clase principal que nos permite gestionar las ligas, equipos y jugadores con Hibernate.
 * Realizamos las operaciones respectivas con CRUD y consultas personalizadas.
 */
public class Main {
    public static void main(String[] args) {
        // Inicialización de la factorias de sesiones por el archivo para su configuración
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = null;

        try {
            // Iniciamos la transacción: asegurando la integridad de los datos
            tx = session.beginTransaction();

            // PERSISTENCIA DE DATOS ---
            Liga liga = new Liga("Liga DAM 2026", "2026-09-01", "2027-05-30");
            session.persist(liga);

            Entrenador ent1 = new Entrenador("Ancelotti", "Pro", 25);
            Entrenador ent2 = new Entrenador("Flick", "Pro", 12);
            Entrenador ent3 = new Entrenador("Simeone", "Pro", 10);
            session.persist(ent1); session.persist(ent2); session.persist(ent3);

            Equipo e1 = new Equipo("Real Madrid", "Madrid", liga, ent1);
            Equipo e2 = new Equipo("FC Barcelona", "Barcelona", liga, ent2);
            Equipo e3 = new Equipo("Atleti", "Madrid", liga, ent3);
            session.persist(e1); session.persist(e2); session.persist(e3);

            // Inserción de jugadores a sus respectivos equipos iniciales
            Jugador j1 = new Jugador("Mbappe", "Delantero", 180.0, 10, "FR", e1);
            Jugador j2 = new Jugador("Vinicius", "Extremo", 150.0, 12, "BR", e1);
            Jugador j3 = new Jugador("Lamine", "Extremo", 100.0, 5, "ES", e2);
            Jugador j4 = new Jugador("Gavi", "MC", 90.0, 2, "ES", e2);
            Jugador j5 = new Jugador("Griezmann", "Delantero", 40.0, 15, "FR", e3);
            Jugador j6 = new Jugador("Oblak", "Portero", 30.0, 0, "SLO", e3);

            session.persist(j1); session.persist(j2); session.persist(j3);
            session.persist(j4); session.persist(j5); session.persist(j6);

            //ACTUALIZACIÓN DE JUGADORES (FICHAJES) ---
            // Se modifica la relación en memoria y usaremos finalmente merge para actualizar la BD
            j3.setEquipo(e1);
            j5.setEquipo(e2);
            session.merge(j3); session.merge(j5);

            // Commit de los cambios en la base de datos MySQL
            tx.commit();
            System.out.println(">>> Operaciones completadas.");

            // CONSULTAS ---
            System.out.println("\n--- 1. LISTA DE EQUIPOS ---");
            List<Equipo> todosEquipos = session.createQuery("FROM Equipo", Equipo.class).list();
            for (Equipo eq : todosEquipos) {
                System.out.println("Equipo: " + eq.getNombre_equipo() + " (" + eq.getCiudad() + ")");
            }

            System.out.println("\n--- 2. JUGADORES DE LA PLANTILLA DEL: REAL MADRID ---");
            Equipo madrid = session.createQuery("FROM Equipo WHERE nombre_equipo = 'Real Madrid'", Equipo.class).uniqueResult();
            if (madrid != null) {
                session.refresh(madrid); // Se refresca para tener la lista de jugadores actualizada
                for (Jugador j : madrid.getJugadores()) {
                    System.out.println("- " + j.getNombre() + " (" + j.getPosicion() + ")");
                }
            }

            // consultas adicionales----
            System.out.println("\n--- 3. CUERPO TÉCNICO---");
            for (Equipo eq : todosEquipos) {
                // Accedemos al objeto Entrenador a través del objeto Equipo
                System.out.println("El " + eq.getNombre_equipo() + " es dirigido por: " + eq.getEntrenador().getNombre());
            }

        } catch (Exception e) {
            // Si hay algun error,no se realiza cambios para no dejar datos corruptos
            if (tx != null && tx.getStatus().canRollback()) tx.rollback();
            e.printStackTrace();
        } finally {
            // Cerramos recursos
            session.close();
            factory.close();
        }
    }
}