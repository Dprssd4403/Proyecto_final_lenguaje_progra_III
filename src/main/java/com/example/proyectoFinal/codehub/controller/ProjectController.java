package com.example.proyectoFinal.codehub.controller;

import com.example.proyectoFinal.codehub.model.Project;
import com.example.proyectoFinal.codehub.service.ClientService;
import com.example.proyectoFinal.codehub.service.EmployeeService;
import com.example.proyectoFinal.codehub.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final ClientService clientService;
    private final EmployeeService employeeService;

    public ProjectController(ProjectService projectService, ClientService clientService, EmployeeService employeeService) {
        this.projectService = projectService;
        this.clientService = clientService;
        this.employeeService = employeeService;
    }

    @GetMapping
    public String listarProyectos(Model model) {
        model.addAttribute("projects", projectService.obtenerTodosLosProyectos());
        return "projects";
    }

    @GetMapping("/nuevo")
    public String formularioNuevoProyecto(Model model) {
        model.addAttribute("project", new Project());
        model.addAttribute("clients", clientService.obtenerTodosLosClientes());
        model.addAttribute("employees", employeeService.obtenerTodosLosEmpleados());
        return "project-form";
    }

    @PostMapping("/guardar")
    public String guardarProyecto(@ModelAttribute("project") Project project) {
        projectService.guardarProyecto(project);
        return "redirect:/projects";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProyecto(@PathVariable("id") Long id) {
        projectService.eliminarProyecto(id);
        return "redirect:/projects";
    }
}