package com.example.customercrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.customercrud.model.Customer;
import com.example.customercrud.service.CustomerService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @PostMapping
    public Customer addStudent(@RequestBody Customer student) {
        return service.addStudent(student);
    }

    @GetMapping
    public List<Customer> getStudents() {
        return service.getAllStudents();
    }

    @PutMapping("/{id}")
    public Customer updateStudent(@PathVariable Long id,
                                  @RequestBody Customer student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
    }
}
