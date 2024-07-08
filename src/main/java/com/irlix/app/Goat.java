package com.irlix.app;
/**
 * Класс Козёла, расширенный классом Животного
 * @autor Дмитрий Черников
 */

public class Goat extends Animal{
    /**
     * Конструктор козла.
     */
    public Goat() {
        super("Козёл");
    }
    /**
     * Переопределяет метод sayBeforeDeath класса Animal, вызываемый перед смертью.
     */
    @Override
    public void sayBeforeDeath() {
        System.out.println("Бееееее!");
    }
}
