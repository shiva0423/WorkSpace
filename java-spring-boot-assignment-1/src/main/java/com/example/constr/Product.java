package com.example.constr;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Product {

    private String productName;
    private String productBrand;
    private float productPrice;
    private Category category;

   // not need to add @AutoWired , as it is implicit
    public Product(Category category) {
        this.category = category;
    }

    public String getProductName() {
        return productName;
    }

    @Value("${product.name}")
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductBrand() {
        return productBrand;
    }
    @Value("${product.brand}")
    public void setProductBrand(String productBrand) {
        this.productBrand = productBrand;
    }

    public float getProductPrice() {
        return productPrice;
    }

    @Value("${product.price}")
    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productName='" + productName + '\'' +
                ", productBrand='" + productBrand + '\'' +
                ", productPrice=" + productPrice +
                ", category=" + category +
                '}';
    }
}
