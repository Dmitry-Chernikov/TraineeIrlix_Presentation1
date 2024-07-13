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

        Fridge fridge = ctx.getBean("fridge", Fridge.class);

        Dairy milk = ctx.getBean("milk", Dairy.class);
        Dairy kefir = ctx.getBean("kefir", Dairy.class);
        Herbal oil  = ctx.getBean("sunflower_oil", Herbal.class);
        Herbal cucumber= ctx.getBean("cucumber", Herbal.class);

        fridge.addProduct(milk);
        fridge.addProduct(kefir);
        fridge.addProduct(oil);
        fridge.addProduct(cucumber);

        fridge.lookFridge();

    }
}
