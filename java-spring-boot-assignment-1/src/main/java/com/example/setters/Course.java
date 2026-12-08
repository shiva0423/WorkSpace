package com.example.setters;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Course {

    private String courseName;
    private float price;
    private  Trainer trainer;

    public String getCourseName() {
        return courseName;
    }

    @Value("${course.name}")
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public float getPrice() {
        return price;
    }
    @Value("${course.price}")
    public void setPrice(float price) {
        this.price = price;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    // Setter base inject.
    @Autowired
    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", price=" + price +
                ", trainer=" + trainer +
                '}';
    }
}
