package com.irlix.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//@SpringBootApplication
public class App
{

    public static void main( String[] args )
    {
        //SpringApplication.run(App.class, args);
        //ApplicationContext ctx = new AnnotationConfigApplicationContext(MyServiceImpl.class, Dependency1.class, Dependency2.class);
        //MyService myService = ctx.getBean(MyService.class);
        //myService.doStuff();

        //ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        //TestBean testBean = ctx.getBean(TestBean.class);
        //Object object = testBean.getObject();

        //AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        //ctx.register(AppConfig.class);
        //ctx.refresh();
        //TestBean testBean = ctx.getBean(TestBean.class);
        //Object object = testBean.getObject();
        //System.out.println(object);

        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        ctx.scan("com.irlix"); //чтобы найти любой @Component аннотированные класс
        ctx.refresh();

        Hunter hunter = new Hunter();

        Frog frog= ctx.getBean(Frog.class);
        hunter.setCurrentAnimal(frog);
        hunter.killAnimal();
        hunter.getCurrentAnimal().sayBeforeDeath();

        Goat goat= ctx.getBean(Goat.class);
        hunter.setCurrentAnimal(goat);
        hunter.killAnimal();
        hunter.getCurrentAnimal().sayBeforeDeath();

        Goose goose= ctx.getBean(Goose.class);
        hunter.setCurrentAnimal(goose);
        hunter.killAnimal();
        hunter.getCurrentAnimal().sayBeforeDeath();
    }
}
