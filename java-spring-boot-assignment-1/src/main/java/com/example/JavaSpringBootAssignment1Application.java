package com.example;

import com.example.constr.Product;
import com.example.setters.Course;
import com.example.setters.Trainer;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Arrays;

@SpringBootApplication
public class JavaSpringBootAssignment1Application implements CommandLineRunner, InitializingBean, DisposableBean {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private Course course;
    private Product product;

    // This is constructor base injection
    public JavaSpringBootAssignment1Application(Product product) {
        this.product = product;
    }

    public static void main(String[] args) {
		SpringApplication.run(JavaSpringBootAssignment1Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        // To check the list of beans that are create by the Spring fram work
         // Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
        System.out.println("Setter Bases Injection: "+course);
        System.out.println("Constructor Bases Injection: "+ product);
    }

    @Override
    public void afterPropertiesSet() throws Exception {

    }
    
    @Override
    public void destroy() throws Exception {

    }
}
