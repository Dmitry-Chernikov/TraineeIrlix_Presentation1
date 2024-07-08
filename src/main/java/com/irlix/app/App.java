package com.irlix.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Основной класс App
 * @autor Дмитрий Черников
 */
public class App
{

    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        //ctx.scan("com.irlix"); //чтобы найти любой @Component аннотированные классы из AppConfig и других
        //ctx.refresh();

        Person patrick = ctx.getBean("patrick",Person.class);
        Person spongeBob = ctx.getBean("spongeBob",Person.class);
        Person squidward  = ctx.getBean("squidward", Person.class);

        System.out.println(patrick);
        System.out.println(spongeBob);
        System.out.println(squidward);
    }
}
