package com.irlix.app;

/**
 * Create by dmitry on 13.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 13.07.2024
 * @project : mvn-app
 * Класс SimpleService
 */
@myService(name = "myInitServices")
public class SimpleService {
    @Init
    public void initServices() {
        System.out.println("Init services");
    }
    public void start() {
        System.out.println("Start services");
    }
}
