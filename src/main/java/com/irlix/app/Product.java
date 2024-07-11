package com.irlix.app;

/**
 * @author : Dmitry Chernikov
 * @project : mvn-app
 * Класс Product содержит информацию о товаре.
 */
public class Product {
    private final String name; // Название товара.

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
