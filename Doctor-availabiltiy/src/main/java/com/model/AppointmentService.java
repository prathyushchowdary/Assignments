package com.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AppointmentService {

    private DoctorRepository doctorRepository;

   
    public void setDoctorRepository(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public String book(String doctorId, String dateStr) {
        LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
        List<LocalDate> availableDates = doctorRepository.getAvailability(doctorId);

        if (availableDates.contains(date)) {
            return "Appointment confirmed with " + doctorId + " on " + date;
        } else {
            return "Doctor " + doctorId + " not available on " + date;
        }
    }
}
