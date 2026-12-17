package com.example.demo1.repository;

import com.example.demo1.model.Employee;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class AppRepo {

    private final Map<Long, Employee> employees =
            new ConcurrentHashMap<>();

    // CREATE
    public synchronized Employee save(Employee employee) {

        if (employee.getId() == null) {

            long newId = 1;

            while (employees.containsKey(newId)) {
                newId++;
            }

            employee.setId(newId);
        }

        employees.put(employee.getId(), employee);

        return employee;
    }

    // READ ALL - SORT BY ROLE AND ID
    public List<Employee> findAll() {

        List<Employee> employeeList =
                new ArrayList<>(employees.values());

        employeeList.sort(
                Comparator.comparing(
                        Employee::getRole,
                        Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                ).thenComparing(Employee::getId)
        );

        return employeeList;
    }

    // READ BY ID
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }

    // DELETE
    public synchronized void deleteById(Long id) {
        employees.remove(id);
    }
}
