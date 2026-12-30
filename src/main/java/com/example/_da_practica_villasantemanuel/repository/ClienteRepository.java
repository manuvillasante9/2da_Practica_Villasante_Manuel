package com.example._da_practica_villasantemanuel.repository;

import com.example._da_practica_villasantemanuel.model.Cliente;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
