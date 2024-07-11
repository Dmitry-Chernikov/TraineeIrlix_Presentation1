package com.irlix.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * Класс AppConfig основной класс конфигурации
 * @autor Дмитрий Черников
 */
@Configuration
public class AppConfig {

    @Bean("frog")
    public Animal animalFrog(){ //Лягушка
        return new Frog();
    }

    @Bean("goat")
    public Animal animalGoat(){ //Козел
        return new Goat();
    }

    @Bean("goose")
    public Animal animalGoose(){ //Гусь
        return new Goose();
    }

    @Bean("creator")
    public FactoryHunter  factoryHunter() { //Создатель фабрики
        return new FactoryHunter();
    }
}
