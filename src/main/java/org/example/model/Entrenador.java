package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Entrenador")
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String calificacion;
    private int titulos;

    public Entrenador() {}

    public Entrenador(String nombre, String calificacion, int titulos) {
        this.nombre = nombre;
        this.calificacion = calificacion;
        this.titulos = titulos;
    }

    public String getNombre() { return nombre; }
}