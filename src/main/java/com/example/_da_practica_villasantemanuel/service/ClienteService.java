package com.example._da_practica_villasantemanuel.service;

import com.example._da_practica_villasantemanuel.model.Cliente;
import com.example._da_practica_villasantemanuel.model.Pelicula;
import com.example._da_practica_villasantemanuel.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    ClienteRepository clienteRepository;

    //Crea un cliente
    public Cliente crearCliente(Cliente nuevo){
        return clienteRepository.save(nuevo);

    }

    //Lista todos los clientes
    public List<Cliente> listarClientes(){
        return clienteRepository.findAll();
    }






}
