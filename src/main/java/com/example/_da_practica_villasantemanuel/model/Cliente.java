package com.example._da_practica_villasantemanuel.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column (nullable = false, length = 80)
    private String nombre;

    private String email;

    private LocalDate fechaRegistro;

    /** Películas del cliente. Uso JsonIgnore para que no se repita en bucle en el JSON. */
    private List<Pelicula> peliculas;
    @JsonIgnore
    @OneToMany (mappedBy = "cliente")
    private List<Pelicula> peliculas;




}
