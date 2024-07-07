package com.irlix.app;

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
