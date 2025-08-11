
package com.example.demo.service;

import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository repo;
    public CustomerService(CustomerRepository repo) { this.repo = repo; }

    public Customer create(Customer c) { return repo.save(c); }
    public List<Customer> getAll() { return repo.findAll(); }
    public Optional<Customer> getById(Long id) { return repo.findById(id); }
    public Customer update(Long id, Customer updated) {
        updated.setId(id);
        return repo.save(updated);
    }
    public void delete(Long id) { repo.deleteById(id); }
}