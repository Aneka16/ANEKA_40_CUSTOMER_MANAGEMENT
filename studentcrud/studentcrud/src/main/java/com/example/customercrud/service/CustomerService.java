package com.example.customercrud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.customercrud.model.Customer;
import com.example.customercrud.repository.CustomerRepository;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository repo;

    // CREATE
    public Customer addStudent(Customer s) {
        return repo.save(s);
    }

    // READ
    public List<Customer> getAllStudents() {
        return repo.findAll();
    }

    // UPDATE
    public Customer updateStudent(Long id, Customer student) {
        Customer existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setName(student.getName());
        existing.setAddress(student.getAddress());

        return repo.save(existing);
    }

    // DELETE
    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}
