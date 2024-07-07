package com.irlix.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */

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

        Patrick patrick = ctx.getBean(Patrick.class);
        SpongeBob spongeBob = ctx.getBean(SpongeBob.class);
        Squidward squidward  = ctx.getBean(Squidward.class);

        //System.out.println("Name: " + patrick.getName() + " age: " + patrick.getAge());
        //System.out.println("Name: "  + spongeBob.getName()  +  " age: "  + spongeBob.getAge());
        //System.out.println("Name: "  + squidward.getName()  +  " age: "  + squidward.getAge());

        System.out.println(patrick);
        System.out.println(spongeBob);
        System.out.println(squidward);

    }
}
