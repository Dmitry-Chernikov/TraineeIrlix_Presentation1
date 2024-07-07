package com.irlix.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Configuration
//@ComponentScan(basePackages = "com.irlix") //чтобы найти любой @Component аннотированные классы
public class AppConfig {
    //@Bean("myTestBean")
    //@Scope("prototype")

    @Bean
    public Frog animalFrog(){ //Лягушка
        return new Frog();
    }

    @Bean
    public Goat animalGoat(){ //Козел
        return new Goat();
    }

    @Bean
    public Goose animalGoogle(){ //Гусь
        return new Goose();
    }

}
