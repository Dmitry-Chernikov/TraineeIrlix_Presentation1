package com.irlix.app;
/**
 * Класс Гуся, расширенный классом Животного
 * @autor Дмитрий Черников
 */

public class Goose extends Animal {
    /**
     * Конструктор гуся.
     */
    public Goose() {
        super("Гусь");
    }
    /**
     * Переопределяет метод sayBeforeDeath класса Animal, вызываемый перед смертью.
     */
    @Override
    public void sayBeforeDeath() {
        System.out.println("Кря Кря!");
    }
}
