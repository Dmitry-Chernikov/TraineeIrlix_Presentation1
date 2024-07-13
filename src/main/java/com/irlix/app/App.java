package com.irlix.app;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * Create by dmitry on 13.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 13.07.2024
 * @project : mvn-app
 * Класс App
 */
public class App {
    static Map<String, Object> servicesMap = new HashMap<>();

    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
        inspectService(SimpleService.class);
        inspectService(LazyService.class);
        inspectService(String.class);

        loadService(SimpleService.class.getName());
        loadService(LazyService.class.getName());
        loadService("java.lang.String");

        System.out.println("В Map нашли объект: " + servicesMap.get("myInitServices"));
    }

    static void inspectService(Class<?> service) {
        if (service.isAnnotationPresent(myService.class)) { // проверяем наличие аннотации
            System.out.println("Класс с аннотацией myService: " + service.getName());
            System.out.println("Я аннотация привет всем!!!");
            if( service.getAnnotation(myService.class) != null){
                for (Method met : (service.getMethods())){
                    for (Annotation ann : (met.getAnnotations())){

                        if (ann.annotationType().equals(Init.class)) {
                            System.out.println("Метод с аннотацией Init: найден");
                            System.out.println("Я аннотация привет всем!!!");
                        }else {
                            System.out.println("Метод с аннотацией Init: не найден");
                        }
                    }

                }
            }

        }
    }
    static void loadService(String className) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
        Class<?> service = Class.forName(className);
        if (service.isAnnotationPresent(myService.class)) {
            Object servObject = service.newInstance();
            servicesMap.put((service.getAnnotation(myService.class)).name(), servObject);
        }
    }
}
