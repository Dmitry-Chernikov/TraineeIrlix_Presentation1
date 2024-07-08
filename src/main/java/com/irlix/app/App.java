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
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        Hunter hunter = new Hunter();

        Animal frog= ctx.getBean("Frog", Animal.class);
        hunter.setCurrentAnimal(frog);
        hunter.killAnimal();
        hunter.getCurrentAnimal().sayBeforeDeath();

        Animal goat= ctx.getBean("Goat", Animal.class);
        hunter.setCurrentAnimal(goat);
        hunter.killAnimal();
        hunter.getCurrentAnimal().sayBeforeDeath();

        Animal goose= ctx.getBean("Goose", Animal.class);
        hunter.setCurrentAnimal(goose);
        hunter.killAnimal();
        hunter.getCurrentAnimal().sayBeforeDeath();
    }
}
