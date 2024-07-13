package com.irlix.app;

/**
 * Create by dmitry on 13.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 13.07.2024
 * @project : mvn-app
 * Класс LazyService
 */
@myService(name = "myLazyService")
public class LazyService {
    @Init
    public void lazyInit() throws Exception {
        System.out.println("Lazy Init Service");
    }
}
