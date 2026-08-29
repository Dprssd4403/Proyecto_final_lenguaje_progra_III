package com.example.proyectoFinal.codehub.service;

import com.example.proyectoFinal.codehub.model.Project;
import com.example.proyectoFinal.codehub.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<Project> obtenerTodosLosProyectos() {
        return projectRepository.findAll();
    }

    public Project guardarProyecto(Project project) {
        return projectRepository.save(project);
    }

    public void eliminarProyecto(Long id) {
        projectRepository.deleteById(id);
    }
}