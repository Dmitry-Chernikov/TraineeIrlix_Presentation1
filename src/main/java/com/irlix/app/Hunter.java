package com.irlix.app;
/**
 * Класс Охотника со свойствами <b>currentAnimal</b> которое указывает на текущее животное которое будет убито
 * @autor Дмитрий Черников
 */
public class Hunter {
    private Animal currentAnimal;
    /**
     * Функция возвращает текущее животное
     */
    public Animal getCurrentAnimal() {
        return currentAnimal;
    }
    /**
     * Процедура захватывает текущее животное и устанавливает на мушку текущее животное
     */
    public void setCurrentAnimal(Animal currentAnimal) {
        this.currentAnimal = currentAnimal;
        System.out.println("Стреляю в " + this.currentAnimal.getName() );
    }
    /**
     * Процедура убивает текущее животное
     */
    public void killAnimal() {
        System.out.println("Попал!");

    }
}
