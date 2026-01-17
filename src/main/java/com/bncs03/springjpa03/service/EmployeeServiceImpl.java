package com.bncs03.springjpa03.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bncs03.springjpa03.model.Employee;
import com.bncs03.springjpa03.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
   @Autowired	
    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Employee addEmployee(Employee employee) {
        if (repository.existsById(employee.getId())) {
            throw new RuntimeException("Employee already exists");
        }
        return repository.save(employee);
    }

    @Override
    public Employee updateEmployee(int id, double salary, String designation) {
        Employee emp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        emp.setSalary(salary);
        emp.setDesignation(designation);
        return repository.save(emp);
    }

    @Override
    public void deleteEmployee(int id) {
        repository.deleteById(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    @Override
    public Optional<Employee> getEmployeeById(int id) {
        return repository.findById(id);
    }
}
