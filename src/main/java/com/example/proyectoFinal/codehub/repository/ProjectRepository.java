package com.example.proyectoFinal.codehub.repository;

import com.example.proyectoFinal.codehub.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
}