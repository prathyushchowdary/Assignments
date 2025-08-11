package com.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class DoctorRepository {

  
    private Map<String, List<String>> doctorAvailabilityStrings;

    public void setDoctorAvailabilityStrings(Map<String, List<String>> doctorAvailabilityStrings) {
        this.doctorAvailabilityStrings = doctorAvailabilityStrings;
    }

    
    public List<LocalDate> getAvailability(String doctorId) {
        List<String> dates = doctorAvailabilityStrings.getOrDefault(doctorId, new ArrayList<>());
        List<LocalDate> localDates = new ArrayList<>();
        for (String dateStr : dates) {
            localDates.add(LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE));
        }
        return localDates;
    }
}
