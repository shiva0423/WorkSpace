package com.example.constr;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Category {
    private Integer id;
    private String name;

    public Integer getId() {
        return id;
    }

    @Value("${category.id}")
    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    @Value("${category.name}")
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
