package com.example.employee.api.controller;

import com.example.employee.api.model.Employee;
import com.example.employee.api.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    EmployeeRepository employeeRepository;//   /api/employees
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/api/employees")
    public ResponseEntity<Object> createEmployee(@RequestBody Employee employee){
        String hashpwd= passwordEncoder.encode(employee.getPassword());
        employee.setPassword(hashpwd);
        return ResponseEntity.ok(employeeRepository.save(employee));
    }
    @GetMapping("/")
    public String teas(){
        return "working";
    }
    @GetMapping("/api/employees")
    public ResponseEntity<Object> getall(){
        List<Employee> mylist = employeeRepository.findAll();
        if(!mylist.isEmpty()){
            for(Employee emp:mylist){
                emp.setPassword("****");
            }
            return ResponseEntity.ok(mylist);
        }
        return ResponseEntity.status(400).build();
    }
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/api/employees/{id}")
    public ResponseEntity<Object> getbyid(@PathVariable long id){
        Employee employee = employeeRepository.findById(id).orElse(null);
        if(employee!=null)
            return ResponseEntity.ok(employee);
        return ResponseEntity.status(400).build();
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/api/employees/{id}")
    public ResponseEntity<Object> getbayid(@PathVariable long id){
        if(employeeRepository.existsById(id)){
            employeeRepository.deleteById(id);
            return ResponseEntity.status(204).body("Deleted");
        }
        return  ResponseEntity.status(400).body("enter valid id");

    }



    }
