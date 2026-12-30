package com.example._da_practica_villasantemanuel.controller;

import com.example._da_practica_villasantemanuel.model.Pelicula;
import com.example._da_practica_villasantemanuel.service.PeliculaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    private final PeliculaService peliculaService;

    public PeliculaController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    @GetMapping
    public List<Pelicula> listarPeliculas() {
        return peliculaService.peliculaList();
    }


    @PostMapping
    public Pelicula crearPelicula(@RequestBody Pelicula pelicula) {
        return peliculaService.crearPelicula(pelicula);

    }

    @PutMapping("/{id}")
    public Pelicula actualizarPelicula(@PathVariable Long id, @RequestBody Pelicula pelicula) {
        return peliculaService.actualizarPelicula(id, pelicula);
    }

    //
    @DeleteMapping("/{id}")
    public void eliminarPelicula(@PathVariable Long id) {
         peliculaService.eliminarPelicula(id);
    }

}
