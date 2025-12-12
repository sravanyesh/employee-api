package com.example.employee.api.controller;

import com.example.employee.api.model.Employee;
import com.example.employee.api.model.Task;
import com.example.employee.api.repository.EmployeeRepository;
import com.example.employee.api.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {
    @Autowired
    EmployeeRepository employeeRepository;
    @Autowired
    TaskRepository taskRepository;
    @PostMapping("/api/tasks")
    public ResponseEntity<Object> createtask(@RequestBody Task task){
        String currentuser= SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.println("Username "+currentuser);
        Employee employee = employeeRepository.findByEmail(currentuser);
        task.setAssignedTo(employee);
        return ResponseEntity.ok(taskRepository.save(task));
    }
}
