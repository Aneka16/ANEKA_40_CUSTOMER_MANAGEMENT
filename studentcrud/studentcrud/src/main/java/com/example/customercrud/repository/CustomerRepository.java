package com.example.customercrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customercrud.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
