package com.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.model.AppointmentService;

public class HealthCareMain {
    public static void main(String[] args) {
        
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

       
        AppointmentService appointmentService = (AppointmentService) context.getBean("appointmentService");

        
        String doctorId1 = (String) context.getBean("doctorId1");
        String date1 = (String) context.getBean("date1");

        String doctorId2 = (String) context.getBean("doctorId2");
        String date2 = (String) context.getBean("date2");

     
        System.out.println("Booking 1: " + appointmentService.book(doctorId1, date1));
        System.out.println("Booking 2: " + appointmentService.book(doctorId2, date2));
    }
}
