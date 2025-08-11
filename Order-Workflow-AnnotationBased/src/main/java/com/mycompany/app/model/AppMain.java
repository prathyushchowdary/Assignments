package com.mycompany.app.model;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        OrderService orderService = context.getBean(OrderService.class);

        String result = orderService.checkout("CART001");
        System.out.println(result);

        ((ClassPathXmlApplicationContext) context).close();
    }
}
