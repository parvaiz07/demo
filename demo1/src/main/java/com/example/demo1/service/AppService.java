 package com.example.demo1.service;

import com.example.demo1.model.Employee;
import com.example.demo1.repository.AppRepo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppService {

    private final AppRepo appRepo;

    public AppService(AppRepo appRepo) {
        this.appRepo = appRepo;
    }

    // CREATE
    public Employee addEmployee(Employee employee) {
        return appRepo.save(employee);
    }

    // READ ALL
    public List<Employee> getAllEmployees() {
        return appRepo.findAll();
    }

    // READ BY ID
    public Employee getEmployeeById(Long id) {
        return appRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));
    }

    // UPDATE
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existingEmployee = getEmployeeById(id);

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setRole(employee.getRole());
        existingEmployee.setSalary(employee.getSalary());

        return appRepo.save(existingEmployee);
    }

    // DELETE
    public void deleteEmployee(Long id) {
        getEmployeeById(id);
        appRepo.deleteById(id);
    }
}