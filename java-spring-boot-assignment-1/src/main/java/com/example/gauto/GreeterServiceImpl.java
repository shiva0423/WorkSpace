package com.example.gauto;

import org.springframework.stereotype.Component;

@Component
public class GreeterServiceImpl implements IGreeter{
    @Override
    public String greetUser(String username) {
        return "Welcome "+username;
    }
}
