package com.mycompany.app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.Arrays;

@Component
public class OrderServiceImpl implements OrderService {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private CartValidator cartValidator;

    @PostConstruct
    public void init() {
        System.out.println("OrderService initialized...");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("OrderService cleaning up resources...");
    }

    @Override
    public String checkout(String cartId) {
        if (!cartValidator.validateCart(cartId)) {
            return "Cart is invalid";
        }

        
        Order order = new Order(cartId, Arrays.asList("ITEM001", "ITEM002"));

        for (String item : order.getItemIds()) {
            if (!inventoryService.isAvailable(item)) {
                return "Item out of stock: " + item;
            }
        }
        return "Checkout successful for " + cartId;
    }
}
