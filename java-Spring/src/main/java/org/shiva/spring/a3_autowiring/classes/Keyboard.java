package org.shiva.spring.a3_autowiring.classes;

import org.shiva.spring.a3_autowiring.interfaces.IInstrument;
import org.springframework.stereotype.Component;

@Component
public class Keyboard implements IInstrument {
    @Override
    public void play(String song) {
        System.out.println("playing this "+song +" using keyboard");
    }
}
