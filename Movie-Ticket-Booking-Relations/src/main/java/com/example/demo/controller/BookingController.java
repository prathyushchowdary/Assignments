
package com.example.demo.controller;

import com.example.demo.model.Booking;
import com.example.demo.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService service;
    public BookingController(BookingService service) { this.service = service; }

    @GetMapping
    public List<Booking> all() { return service.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Booking> get(@PathVariable Long id) {
        return service.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // Create booking: accepts simple form parameters in JSON body
    // Example body below shows how to call
    @PostMapping
    public Booking create(@RequestBody BookingCreateRequest req) {
        return service.create(req.getCustomerId(), req.getMovieId(), req.getTheaterId(), req.getSeats());
    }

    @PutMapping("/{id}")
    public Booking update(@PathVariable Long id, @RequestBody Booking booking) {
        return service.update(id, booking);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/by-customer/{customerId}")
    public List<Booking> byCustomer(@PathVariable Long customerId) { return service.getByCustomer(customerId); }

    // inner static DTO for create to avoid polluting model binding
    public static class BookingCreateRequest {
        private Long customerId;
        private Long movieId;
        private Long theaterId;
        private int seats;
        // getters and setters
        public Long getCustomerId() { return customerId; }
        public void setCustomerId(Long customerId) { this.customerId = customerId; }
        public Long getMovieId() { return movieId; }
        public void setMovieId(Long movieId) { this.movieId = movieId; }
        public Long getTheaterId() { return theaterId; }
        public void setTheaterId(Long theaterId) { this.theaterId = theaterId; }
        public int getSeats() { return seats; }
        public void setSeats(int seats) { this.seats = seats; }
    }
}