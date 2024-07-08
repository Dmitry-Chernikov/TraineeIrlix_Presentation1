package com.irlix.app;
/**
 * Класс Лягушки, расширенный классом Животного
 * @autor Дмитрий Черников
 */

public class Frog extends Animal{
    /**
     * Конструктор лягушки.
     */
    public Frog(){
        super("Лягушка");
    }
    /**
     * Переопределяет метод sayBeforeDeath класса Animal, вызываемый перед смертью.
     */
    @Override
    public void sayBeforeDeath() {
        System.out.println("Ква Ква!");
    }
}
