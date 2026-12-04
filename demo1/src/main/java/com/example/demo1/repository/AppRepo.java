
package com.example.demo1.repository;

import com.example.demo1.model.Employee;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class AppRepo {

    private final Map<Long, Employee> employees =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    // CREATE
    public Employee save(Employee employee) {

        if (employee.getId() == null) {
            employee.setId(idGenerator.getAndIncrement());
        }

        employees.put(employee.getId(), employee);

        return employee;
    }

    // READ ALL
    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }

    // READ BY ID
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }

    // DELETE
    public void deleteById(Long id) {
        employees.remove(id);
    }
}
