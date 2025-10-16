package com.example.demo.model;

import jakarta.persistence.*;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "pelicula")
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpelicula")
    private Integer idpelicula; 

    @Column(name = "nombre", length = 45, nullable = false)
    private String nombre; 

    @Column(name = "director", length = 45, nullable = false)
    private String director; 

    
    @Temporal(TemporalType.DATE)
    @Column(name = "fechaEstreno", nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fechaEstreno; 

 
    @ManyToOne
    @JoinColumn(name = "idgenero", nullable = false)
    private Genero genero;



    public Pelicula() {}

    public Pelicula(String nombre, String director, Date fechaEstreno, Genero genero) {
        this.nombre = nombre;
        this.director = director;
        this.fechaEstreno = fechaEstreno;
        this.genero = genero;
    }



    public Integer getIdpelicula() {
        return idpelicula;
    }

    public void setIdpelicula(Integer idpelicula) {
        this.idpelicula = idpelicula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Date getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(Date fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
}
