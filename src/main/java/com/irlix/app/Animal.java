package com.irlix.app;
/**
 * Абстрактный класс животного <b>name</b> имя животного
 * @autor Дмитрий Черников
 */
public abstract class Animal {
    private String name;
    /**
     * Конструктор гуся.
     */
    public Animal(String name) {
        this.name = name;
    }
    /**
     * Возвращает имя животного
     * @return имя животного String
     */
    public String getName() {
        return name;
    }
    /**
     * Устанавливает имя животного
     * @param name тип String
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * Метод абстрактный который должен реализоватся в наследниках, возвращает имя животного
     */
    public abstract void sayBeforeDeath();
}
