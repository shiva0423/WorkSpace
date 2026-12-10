package org.shiva.spring.a3_autowiring.classes;

import org.shiva.spring.a3_autowiring.interfaces.IInstrument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Performer {

    @Autowired
    private IInstrument guitarObject;  // This is AutoWired by name. Same name as the bean name i.e guitarObject is the bean of Guitar class

    @Autowired
    @Qualifier("keyboard")
    private IInstrument keyboardObject;

    public IInstrument violinObject;

    // This is Constructor-based DI Autowired is not required as it is implicit.
    public Performer(@Qualifier("violin") IInstrument violinObject) {
        this.violinObject = violinObject;
    }

    public void playSong(String type, String song) {
        if (type.equalsIgnoreCase("guitar")) {
            guitarObject.play(song);
        } else if (type.equalsIgnoreCase("keyboard")) {
            keyboardObject.play(song);
        } else if (type.equalsIgnoreCase("violin")) {
            violinObject.play(song);
        }else
            System.out.println("Invalid Instrument Type");
    }
}
