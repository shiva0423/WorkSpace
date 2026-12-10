package com.example.jauto;

import org.springframework.stereotype.Component;

@Component
public class Performer {

    private IInstrument instrument;

    public Performer(IInstrument instrument) {
        this.instrument = instrument;
    }

    public void bandMusic(String song) {
        instrument.playSong( song);
    }
}
