package com.employee.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeTag;

    private String email;

    private String username;

    private String regNumber;

    private String password;

    @ManyToOne()
    @JsonBackReference
    @JsonIgnore
    @JoinColumn(name="user_id", nullable = false)
    private User user;
}