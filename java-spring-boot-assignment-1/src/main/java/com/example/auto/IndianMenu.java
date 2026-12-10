package com.example.auto;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class IndianMenu implements IMenu{
    @Override
    public List<String> itemsAvailable() {
        return List.of("Chicken", "Rice", "Pizza");
    }
}
