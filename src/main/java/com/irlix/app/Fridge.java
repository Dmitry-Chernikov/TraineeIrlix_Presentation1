package com.irlix.app;

import java.util.ArrayList;
import java.util.List;

public class Fridge {
    private String model;
    private List<Product> products;

    public Fridge(String model, int capacity) {
        this.model= model;
        this.products = new ArrayList<>(capacity);
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model= model;
    }

    public List<Product> getProducts() {
        return this.products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product)  {
        this.products.add(product);
    }
    public void lookFridge(){
        System.out.println("Холодильник: " + this.model);
        for (Product product : this.products) {
            System.out.println(product.getName());
        }
    }
}
