package com.irlix.app;
/**
 * Класс Охотника со свойствами <b>currentAnimal</b> которое указывает на текущее животное которое будет убито
 * @autor Дмитрий Черников
 */
public class Hunter {
    private Animal currentAnimal;

    public Animal getCurrentAnimal() {
        return currentAnimal;
    }

    public void setCurrentAnimal(Animal currentAnimal) {
        this.currentAnimal = currentAnimal;
        System.out.println("Стреляю в " + this.currentAnimal.getName() );
    }

    public void killAnimal() {
        System.out.println("Попал!");

    }
}
