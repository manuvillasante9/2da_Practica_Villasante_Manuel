package com.example._da_practica_villasantemanuel.controller;

import com.example._da_practica_villasantemanuel.model.Cliente;
import com.example._da_practica_villasantemanuel.model.Pelicula;
import com.example._da_practica_villasantemanuel.service.ClienteService;
import com.example._da_practica_villasantemanuel.service.PeliculaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;
    private final PeliculaService peliculaService;


    public ClienteController(ClienteService clienteService, PeliculaService peliculaService) {
        this.clienteService = clienteService;
        this.peliculaService = peliculaService;
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteService.listarClientes();
    }

    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return clienteService.crearCliente(cliente);
    }

    @GetMapping("/{id}/peliculas")
    public List<Pelicula> listarPeliculasPorId(@PathVariable Long id) {
        return peliculaService.buscarPorId(id);
    }


}
