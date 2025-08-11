

package com.example.demo.service;

import com.example.demo.model.Booking;
import com.example.demo.model.Customer;
import com.example.demo.model.Movie;
import com.example.demo.model.Theater;
import com.example.demo.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    private final BookingRepository bookingRepo;
    private final CustomerService customerService;
    private final MovieService movieService;
    private final TheaterService theaterService;

    public BookingService(BookingRepository bookingRepo, CustomerService customerService,
                          MovieService movieService, TheaterService theaterService) {
        this.bookingRepo = bookingRepo;
        this.customerService = customerService;
        this.movieService = movieService;
        this.theaterService = theaterService;
    }

    @Transactional
    public Booking create(Long customerId, Long movieId, Long theaterId, int seats) {
        Customer customer = customerService.getById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        Movie movie = movieService.getById(movieId).orElseThrow(() -> new RuntimeException("Movie not found"));
        Theater theater = theaterService.getById(theaterId).orElseThrow(() -> new RuntimeException("Theater not found"));

        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setMovie(movie);
        booking.setTheater(theater);
        booking.setSeats(seats);
        booking.setBookingDate(LocalDateTime.now());

        return bookingRepo.save(booking);
    }

    public List<Booking> getAll() { return bookingRepo.findAll(); }
    public Optional<Booking> getById(Long id) { return bookingRepo.findById(id); }
    public Booking update(Long id, Booking updated) {
        updated.setId(id);
        return bookingRepo.save(updated);
    }
    public void delete(Long id) { bookingRepo.deleteById(id); }

    public List<Booking> getByCustomer(Long customerId) {
        Customer c = customerService.getById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        return bookingRepo.findByCustomer(c);
    }
}
