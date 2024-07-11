package com.irlix.app;

/**
 * @author : Dmitry Chernikov
 * @project : mvn-app
 * Класс Herbal описывает информацию о растительных продуктах
 */
public class Herbal extends Product{
    private String nameHеrbal; //   название дерева на котором собрали продукт

    /** Конструктор создает объект класса Herbal
     * @param nameProduct - название продукта передаётся в конструктор класса Product
     * @param nameHerbal    - название растительных продуктов
     */
    public Herbal(String nameProduct, String nameHerbal) {
        super(nameProduct);
        this.nameHеrbal = nameHerbal;
    }

    public String getNameHеrbal() {
        return nameHеrbal;
    }

    public void setNameHеrbal(String nameHеrbal) {
        this.nameHеrbal = nameHеrbal;
    }
}
