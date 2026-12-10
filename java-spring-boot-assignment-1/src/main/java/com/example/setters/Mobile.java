package com.example.setters;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Mobile {

    private String model;
    private String brand;
    private float price;
    private Features features;

    public String getModel() {
        return model;
    }

    @Value("${mobile.model}")
    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }
    @Value("${mobile.brand}")
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public float getPrice() {
        return price;
    }

    @Value("${mobile.price}")
    public void setPrice(float price) {
        this.price = price;
    }

    public Features getFeatures() {return features;}

    // Setter base inject.
    @Autowired
    public void setFeatures(Features features) {
        this.features = features;
    }

    @Override
    public String toString() {
        return "Mobile{" +
                "model='" + model + '\'' +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                ", features=" + features +
                '}';
    }
}
