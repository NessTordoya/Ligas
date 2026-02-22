package org.example.model;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "Ligas")
public class Liga {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre_liga;
    private String fecha_inicio;
    private String fecha_fin;

    @OneToMany(mappedBy = "liga", cascade = CascadeType.ALL)
    private List<Equipo> equipos;

    public Liga() {}
    public Liga(String nombre, String inicio, String fin) {
        this.nombre_liga = nombre;
        this.fecha_inicio = inicio;
        this.fecha_fin = fin;
    }
    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre_liga; }
}