package org.example.spring.rest.controller;

import org.example.spring.rest.entity.Employee;
import org.example.spring.rest.exception.SrException;
import org.example.spring.rest.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static java.util.Objects.isNull;

@RestController
@RequestMapping({"/api"})
public class DefaultController {

    private final EmployeeService employeeService;

    @Autowired
    public DefaultController(final EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getEmployees() {
        return ResponseEntity
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(employeeService.findAll());
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> getEmployee(final @PathVariable("id") int id) {
        var employee = tryToFindEmployeeById(id);
        return ResponseEntity
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(employee);
    }

    @PostMapping("/employees")
    public ResponseEntity<Employee> addEmployee(final @RequestBody Employee employee) {
        employeeService.save(employee);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .contentType(MediaType.APPLICATION_JSON)
                .body(employee);
    }

    @PutMapping("/employees")
    public ResponseEntity<Employee> updateEmployee(final @RequestBody Employee employee) {
        tryToFindEmployeeById(employee.getId());
        employeeService.save(employee);
        return ResponseEntity
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(employee);
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<String> deleteEmployee(final @PathVariable("id") int id) {
        tryToFindEmployeeById(id);
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private Employee tryToFindEmployeeById(final int id) {
        var employee = employeeService.findById(id);
        if (isNull(employee)) {
            throw new SrException.NoSuchEmployeeException("No such employee with ID %s found"
                    .formatted(id));
        }
        return employee;
    }
}
