package com.example._da_practica_villasantemanuel.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "peliculas")
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String titulo;

    private String director;


    @Column(nullable = false)
    private int anio;

    private String genero;

    private String formato;

    private int duracion;

    /** Cliente que tiene la película. Muchas películas pueden ser del mismo cliente. */
    private Cliente cliente;
    @ManyToOne
    @JoinColumn(name = "cliente_id",nullable = false)
    private Cliente cliente;






}
