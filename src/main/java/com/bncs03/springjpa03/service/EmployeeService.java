package com.bncs03.springjpa03.service;

import com.bncs03.springjpa03.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    Employee updateEmployee(int id, double salary, String designation);

    void deleteEmployee(int id);

    List<Employee> getAllEmployees();

    Optional<Employee> getEmployeeById(int id);
}
