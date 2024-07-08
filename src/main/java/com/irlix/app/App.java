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

        Hunter hunter = ctx.getBean("hunter", Hunter.class);

        Animal frog= ctx.getBean("frog", Animal.class);
        hunter.setCurrentAnimal(frog);
        hunter.killAnimal();
        hunter.getCurrentAnimal().sayBeforeDeath();

        Animal goat= ctx.getBean("goat", Animal.class);
        hunter.setCurrentAnimal(goat);
        hunter.killAnimal();
        hunter.getCurrentAnimal().sayBeforeDeath();

        Animal goose= ctx.getBean("goose", Animal.class);
        hunter.setCurrentAnimal(goose);
        hunter.killAnimal();
        hunter.getCurrentAnimal().sayBeforeDeath();
    }
}
