package com.irlix.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Configuration
//@ComponentScan(basePackages = "com.irlix") //чтобы найти любой @Component аннотированные классы
public class AppConfig {
    @Bean("myTestBean")
    @Scope("prototype")
    public TestBean testBean() {
        return new TestBean();
    }

    @Bean
    public SpongeBob spongeBob() {
        return new SpongeBob("Sponge bob", 14);
    }

    @Bean
    public Patrick patrick() {
        return new Patrick("Patrick", 20);
    }

    @Bean
    public Squidward squidward() {
        return new Squidward("Squidward", 50);
    }
}
