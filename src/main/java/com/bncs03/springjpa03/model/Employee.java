package com.bncs03.springjpa03.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    private int id;

    @Column(nullable = false)
    private String name;

    private String designation;

    private double salary;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private LocalDate doj;

    // Required by JPA
    public Employee() {
    }

    public Employee(int id, String name, String designation,
                    double salary, Gender gender, LocalDate doj) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
        this.gender = gender;
        this.doj = doj;
    }

    // -------- Getters & Setters --------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public LocalDate getDoj() {
        return doj;
    }

    public void setDoj(LocalDate doj) {
        this.doj = doj;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", designation='" + designation + '\'' +
                ", salary=" + salary +
                ", gender=" + gender +
                ", doj=" + doj +
                '}';
    }
}
