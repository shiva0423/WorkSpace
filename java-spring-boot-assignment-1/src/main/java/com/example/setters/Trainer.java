package com.example.setters;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Trainer {

    private String trainerName;
    private float trainerExperinace;
    private String trainerSubject;

    public String getTrainerName() {
        return trainerName;
    }

    @Value("${trainer.name}")
    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public float getTrainerExperinace() {
        return trainerExperinace;
    }

    @Value("${trainer.exp}")
    public void setTrainerExperinace(float trainerExperinace) {
        this.trainerExperinace = trainerExperinace;
    }

    public String getTrainerSubject() {
        return trainerSubject;
    }

    @Value("${trainer.subject}")
    public void setTrainerSubject(String trainerSubject) {
        this.trainerSubject = trainerSubject;
    }

    @Override
    public String toString() {
        return "Trainer{" +
                "trainerName='" + trainerName + '\'' +
                ", trainerExperinace=" + trainerExperinace +
                ", trainerSubject='" + trainerSubject + '\'' +
                '}';
    }
}
