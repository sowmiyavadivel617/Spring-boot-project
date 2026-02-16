package com.example.Employee.management.project;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


@Data
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long employee_id;
    private String title;
    private String employee_firstname;
    private String employee_lastname;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private  LocalDate date_of_joining;
    private String Designation;
    private String gender;
    private String email;
    private String address;
    private long contact;
    private double salary;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}

