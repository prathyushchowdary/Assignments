package com.mycompany.app.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class InventoryServiceImpl implements InventoryService {

    @Value("#{'ITEM001,ITEM002,ITEM003'.split(',')}")
    private List<String> availableItems;

    @Override
    public boolean isAvailable(String itemId) {
        return availableItems.contains(itemId);
    }
}
