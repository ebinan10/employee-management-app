package com.employee.controller;

import com.employee.model.Employee;
import com.employee.service.JWTService;
import com.employee.service.employee.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private JWTService jwtService;

    @PostMapping("/{id}")
    public ResponseEntity<Employee> register(@RequestBody Employee employee,@PathVariable Long id){
       employeeService.register(employee, id);
        return ResponseEntity.ok(employee);
    }
}
