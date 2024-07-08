package com.irlix.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * Класс AppConfig основной класс конфигурации
 * @autor Дмитрий Черников
 */
@Configuration
public class AppConfig {

    @Bean("Frog")
    public Animal animalFrog(){ //Лягушка
        return new Frog();
    }

    @Bean("Goat")
    public Animal animalGoat(){ //Козел
        return new Goat();
    }

    @Bean("Goose")
    public Animal animalGoose(){ //Гусь
        return new Goose();
    }

}
