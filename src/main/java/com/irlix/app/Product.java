package com.irlix.app;

/**
 * @author : Dmitry Chernikov
 * @project : mvn-app
 * Абстрактный класс Product содержит информацию о товаре.
 */
public abstract class Product {
    private final String name; // Название товара.

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract  String printInfo();
}
