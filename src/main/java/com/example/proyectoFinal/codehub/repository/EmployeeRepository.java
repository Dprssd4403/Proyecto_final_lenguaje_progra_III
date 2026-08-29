package com.example.proyectoFinal.codehub.repository;

import com.example.proyectoFinal.codehub.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}