package com.bncs03.springjpa03.repository;

import com.bncs03.springjpa03.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
