package com.example;

import com.example.auto.Restaruant;
import com.example.constr.Player;
import com.example.gauto.IGreeter;
import com.example.jauto.Performer;
import com.example.setters.Mobile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class JavaSpringBootAssignment1Application implements CommandLineRunner {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private Mobile course;

    private Player player;

    // This is a constructor base injection impl
    public JavaSpringBootAssignment1Application(Player player) {
        this.player = player;
    }

    @Autowired
    private Restaruant restaruant;

    @Autowired
    private Performer performer;

    @Autowired
    public IGreeter greeter;

    public static void main(String[] args) {
        SpringApplication.run(JavaSpringBootAssignment1Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Setter : " + course);
        System.out.println("Constructor  : " + player);
        System.out.println("Auto : ");
        restaruant.displayMenu().forEach(System.out::println);
        performer.bandMusic("Happy Birthday");
        System.out.println(greeter.greetUser("Shiva"));
    }

}
