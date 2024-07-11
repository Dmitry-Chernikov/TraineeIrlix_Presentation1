package com.irlix.app;

/**
 * Create by dmitry on 11.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 11.07.2024
 * @project : mvn-app
 * Класс FactoryHunter
 */
public class FactoryHunter {
    public Hunter createHunter() {
        return new Hunter();
    }
}
