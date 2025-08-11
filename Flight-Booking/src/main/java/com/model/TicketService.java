package com.model;

import java.util.List;

public class TicketService {
    private FlightService flightservice;

    
    public void setFlightservice(FlightService flightservice) {
        this.flightservice = flightservice;
    }

    public String confirmBooking(String fname, String ticket) {
        List<String> availableSeats = flightservice.checkFlight(fname);
        if (availableSeats.contains(ticket)) {
            return "Booking confirmed for " + ticket + " on " + fname;
        } else {
            return "Flight " + fname + " is full or ticket not found.";
        }
    }
}
