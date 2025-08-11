
package com.example.demo.controller;

import com.example.demo.model.Booking;
import com.example.demo.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    @Autowired
    private BookingService service;

    @GetMapping public List<Booking> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Booking get(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public Booking create(@RequestBody Booking b) { return service.create(b); }
    @PutMapping("/{id}") public Booking update(@PathVariable Long id, @RequestBody Booking b) {
        return service.update(id, b);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}