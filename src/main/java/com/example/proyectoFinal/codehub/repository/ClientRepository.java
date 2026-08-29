package com.example.proyectoFinal.codehub.repository;

import com.example.proyectoFinal.codehub.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}