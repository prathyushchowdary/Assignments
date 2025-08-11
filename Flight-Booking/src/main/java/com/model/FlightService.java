package com.model;

import java.util.List;
import java.util.Map;

public class FlightService {
    private Map<String, List<String>> flight;

    
    public void setFlight(Map<String, List<String>> flight) {
        this.flight = flight;
    }

    public List<String> checkFlight(String flightName) {
        return flight.getOrDefault(flightName, List.of());
    }
}
