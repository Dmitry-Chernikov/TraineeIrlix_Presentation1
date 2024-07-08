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

        Product milk = ctx.getBean("milk", Product.class);
        Product kefir = ctx.getBean("kefir", Product.class);
        Product oil  = ctx.getBean("sunflower_oil", Product.class);
        Product cucumber= ctx.getBean("cucumber", Product.class);

        fridge.addProduct(milk);
        fridge.addProduct(kefir);
        fridge.addProduct(oil);
        fridge.addProduct(cucumber);

        fridge.lookFridge();

    }
}
