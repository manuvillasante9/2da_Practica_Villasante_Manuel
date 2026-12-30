package com.example._da_practica_villasantemanuel.service;

import com.example._da_practica_villasantemanuel.model.Pelicula;
import com.example._da_practica_villasantemanuel.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio con las operaciones de las películas.
 */

@Service
public class PeliculaService {

    @Autowired
    PeliculaRepository peliculaRepository;

    /**
     * Devuelve todas las películas.
     */
    public List<Pelicula> peliculaList() {
        return peliculaRepository.findAll();
    }

    /**
     * Guarda una película nueva.
     */
    public Pelicula crearPelicula(Pelicula pelicula) {
        if (pelicula.getTitulo() == " ") {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        } else {

            return peliculaRepository.save(pelicula);
        }


    }

    /**
     * Busca las películas de un cliente.
     */
    public List<Pelicula> buscarPorId(Long usuarioId) {
        return peliculaRepository.findAllByCliente_Id(usuarioId);
    }

    /**
     * Busca una película por su id. Si no existe, lanza una excepción.
     */
    public Pelicula obtenerDatos(Long id) {
        return peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe la película con ese ID" + id));
    }

    /**
     * Cambia los datos de una película que ya existe.
     */
    public Pelicula actualizarPelicula(Long id, Pelicula datos) {
        Pelicula existente = obtenerDatos(id);

        //Cambia los campos con los datos nuevos
        existente.setAnio(datos.getAnio());
        existente.setCliente(datos.getCliente());
        existente.setDirector(datos.getDirector());
        existente.setDuracion(datos.getDuracion());
        existente.setTitulo(datos.getTitulo());
        existente.setGenero(datos.getGenero());
        existente.setFormato(datos.getFormato());

        return peliculaRepository.save(existente);

    }

    /**
     * Borra una película. Antes comprueba que existe.
     */
    public void eliminarPelicula(Long id) {
        if (!peliculaRepository.existsById(id)) {
            throw new RuntimeException("La película con id " + id + " no existe");
        }
        peliculaRepository.deleteById(id);


    }
}
