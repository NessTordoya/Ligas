package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Jugador")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String posicion;

    @Column(name = "valor_mercado")
    private double valor_mercado;

    private int goles;
    private String nacionalidad;

    // Relación Muchos a Uno: Muchos de los jugadores pertenecen a un solo equipo
    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    public Jugador() {}

    public Jugador(String nombre, String posicion, double valor_mercado, int goles, String nacionalidad, Equipo equipo) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.valor_mercado = valor_mercado;
        this.goles = goles;
        this.nacionalidad = nacionalidad;
        this.equipo = equipo;
    }

    // Getters y Setters necesarios
    public String getNombre() { return nombre; }
    public String getPosicion() { return posicion; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }
}