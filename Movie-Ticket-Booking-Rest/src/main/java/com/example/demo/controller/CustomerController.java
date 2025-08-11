package com.example.demo.controller;

import com.example.demo.model.Customer;
import com.example.demo.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @Autowired
    private CustomerService service;

    @GetMapping public List<Customer> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Customer get(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public Customer create(@RequestBody Customer c) { return service.create(c); }
    @PutMapping("/{id}") public Customer update(@PathVariable Long id, @RequestBody Customer c) {
        return service.update(id, c);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}