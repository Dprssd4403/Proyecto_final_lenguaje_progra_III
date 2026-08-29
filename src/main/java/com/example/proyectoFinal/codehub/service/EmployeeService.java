package com.example.proyectoFinal.codehub.service;

import com.example.proyectoFinal.codehub.model.Employee;
import com.example.proyectoFinal.codehub.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> obtenerTodosLosEmpleados() {
        return employeeRepository.findAll();
    }

    public Employee guardarEmpleado(Employee employee) {
        return employeeRepository.save(employee);
    }
}