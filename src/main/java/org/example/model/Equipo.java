//es nuestra estructura de relaciones es 1:N,N:1, 1:1
package org.example.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Equipos")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nombre_equipo")
    private String nombre_equipo;

    private String ciudad;

    // Relación Muchos a Uno: Varios equipos pertenecen a una liga
    @ManyToOne
    @JoinColumn(name = "id_liga")
    private Liga liga;

    // Relación Uno a Uno: Un equipo tendra un entrenador
    //  si borramos el equipo, se gestione el entrenador con cascade
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_entrenador")
    private Entrenador entrenador;

    // Relación Uno a Muchos: Un equipo tendra varios jugadores
    // Cargaremos los jugadores automáticamente al consultar el equipocon fetch
    @OneToMany(mappedBy = "equipo", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Jugador> jugadores = new ArrayList<>();

    // Constructor ( x Hibernate)
    public Equipo() {}

    // Constructor para poder inicializar objetos rápidamente
    public Equipo(String nombre_equipo, String ciudad, Liga liga, Entrenador entrenador) {
        this.nombre_equipo = nombre_equipo;
        this.ciudad = ciudad;
        this.liga = liga;
        this.entrenador = entrenador;
    }

    // Getters y Setters para el acceso a datos
    public int getId() { return id; }
    public String getNombre_equipo() { return nombre_equipo; }
    public String getCiudad() { return ciudad; }
    public Entrenador getEntrenador() { return entrenador; }
    public List<Jugador> getJugadores() { return jugadores; }
}