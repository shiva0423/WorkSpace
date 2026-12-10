package com.example.jauto;

import org.springframework.stereotype.Component;

@Component
public class Guitar implements IInstrument{
    @Override
    public void playSong(String song) {
        System.out.println("playing this "+song +" using guitar");
    }
}
