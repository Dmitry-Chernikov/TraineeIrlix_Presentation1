package com.irlix.app;

/**
 * @author : Dmitry Chernikov
 * @project : mvn-app
 * Класс Dairy описывает молочные продукты
 */
public class Dairy extends Product {
    private double fatProcenage; // процент жирности молочного продукта

    /** Конструктор класса Dairy
     * @param nameProduct - название продукта передаётся в конструктор класса Product
     * @param procent процент жирности молочного продукта
     */
    public Dairy(String nameProduct, double procent){
        super(nameProduct);
        this.fatProcenage = procent;
    }
    public double getFatProcenage() {
        return fatProcenage;
    }

    public void setFatProcenage(double fatProcenage) {
        this.fatProcenage = fatProcenage;
    }

    public String printInfo() {
        return "Название продукта: " + getName() + "; " + "Процент жирности: " + fatProcenage;
    }
}
