package com.irlix.app;

/**
 * Create by dmitry on 11.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 11.07.2024
 * @project : mvn-app
 * Класс Head
 */
public class Head {
    private int quantityEyes;   // количество глаз
    private int quantityEars; // количество ушей

    public Head() {
    }

    /** Конструктор класса Head
     * @param quantityEyes количество глаз
     * @param quantityEars количество ушей
     */
    public Head(int quantityEyes, int quantityEars) {
        this.quantityEyes = quantityEyes;
        this.quantityEars = quantityEars;
    }

    public int getQuantityEyes() {
        return quantityEyes;
    }

    public void setQuantityEyes(int quantityEyes) {
        this.quantityEyes = quantityEyes;
    }

    public int getQuantityEars() {
        return quantityEars;
    }

    public void setQuantityEars(int quantityEars) {
        this.quantityEars = quantityEars;
    }

    /** Возвращает строковое представление класса головы.
     * @return строковое представление класса Head
     */
    @Override
    public String toString() {
        return "Head{" +
                "Количество глаз=" + quantityEyes +
                ", Количество ушей=" + quantityEars +
                '}';
    }
}
