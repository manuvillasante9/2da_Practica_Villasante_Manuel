package com.example._da_practica_villasantemanuel.repository;

import com.example._da_practica_villasantemanuel.model.Pelicula;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {

    /**
     * Busca las películas por el id del cliente.
     * Spring crea la consulta con el nombre del método.
     */
    List<Pelicula> findAllByCliente_Id(long clienteId);


}

