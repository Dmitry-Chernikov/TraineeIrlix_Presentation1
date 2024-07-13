package com.irlix.app;

/**
 * @author : Dmitry Chernikov
 * @project : mvn-app
 * Класс Herbal описывает информацию о растительных продуктах
 */
public class Herbal extends Product{
    private String nameHerbal; //   название дерева на котором собрали продукт

    /** Конструктор создает объект класса Herbal
     * @param nameProduct - название продукта передаётся в конструктор класса Product
     * @param nameHerbal    - название растительных продуктов
     */
    public Herbal(String nameProduct, String nameHerbal) {
        super(nameProduct);
        this.nameHerbal = nameHerbal;
    }

    public String getNameHerbal() {
        return nameHerbal;
    }

    public void setNameHerbal(String nameHerbal) {
        this.nameHerbal = nameHerbal;
    }

    public String printInfo() {
        return "Название продукта: " + getName() + "; " + "Название дерева: " + getNameHerbal();
    }
}
