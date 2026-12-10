package com.example.constr;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Accessories {
    private String itemName;
    private Integer itemCount;

    public String getItemName() {
        return itemName;
    }

    @Value("${accessories.name}")
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getItemCount() {
        return itemCount;
    }
    @Value("${accessories.quantity}")
    public void setItemCount(Integer itemCount) {
        this.itemCount = itemCount;
    }

    @Override
    public String toString() {
        return "Accessories{" +
                "itemName='" + itemName + '\'' +
                ", itemCount=" + itemCount +
                '}';
    }
}
