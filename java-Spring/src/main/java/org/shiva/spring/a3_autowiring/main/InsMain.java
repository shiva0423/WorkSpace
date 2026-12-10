package org.shiva.spring.a3_autowiring.main;

import org.shiva.spring.a3_autowiring.classes.Performer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class InsMain {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("org.shiva.spring.a3_autowiring");
        Performer performer = context.getBean(Performer.class);
        performer.playSong("guitar","Song 1");
        performer.playSong("keyboard","Song 2");
        performer.playSong("violin","Song 3");

        /**
         * Output:
         * playing this Song 1 using guitar
         * playing this Song 2 using keyboard
         * playing this Song 3 using violin
         * **/
    }
}
