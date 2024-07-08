package com.irlix.app;

/**
 * Класс персон со свойствами <b>name</b> и <b>age</b>.
 * @autor Дмитрий Черников
 */
public class Person {
    private String name;
    private int age;

    /**
     * Конструктор - создание нового объекта с определенными значениями
     * @param name - имя персоны
     * @param age - количество лет
     */
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Функция возврашает строковое представление объекта
     */
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
