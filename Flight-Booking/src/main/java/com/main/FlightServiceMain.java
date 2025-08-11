package com.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.model.TicketService;

public class FlightServiceMain {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        TicketService ticketservice = (TicketService) context.getBean("ticketservice");

        String result = ticketservice.confirmBooking("FL123", "USER456");
        System.out.println(result);

        String result2 = ticketservice.confirmBooking("FL123", "USER999");
        System.out.println(result2);
    }
}
