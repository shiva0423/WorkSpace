package com.example.auto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Restaruant {

    private IMenu menu;

    @Autowired
    public void setMenu(IMenu menu) {
        this.menu = menu;
    }

    public List<String> displayMenu(){
        return menu.itemsAvailable();
    }

}
