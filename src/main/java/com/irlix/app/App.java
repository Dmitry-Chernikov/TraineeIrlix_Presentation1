package com.irlix.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Класс App основной класс приложения
 * @autor Дмитрий Черников
 */
public class App
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class); //инициализация контекста приложения

        Hydra hydra = ctx.getBean("hydra", Hydra.class);  //получение гидры из контекста

        System.out.println(hydra.toString());  //вывод гидры

        ctx.close(); //закрытие контекста
    }
}
