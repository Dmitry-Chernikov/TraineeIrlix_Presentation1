package com.irlix.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Класс AppConfig - конфигурация для приложения
 * @autor Дмитрий Черников
 */
@Configuration
public class AppConfig {

    /**
     * Бин Sponge Bob
     */
    @Bean(name="spongeBob")
    public Person spongeBob() {
        return new Person("Sponge bob", 14);
    }

    /**
     * Бин Patrick
     */
    @Bean(name="patrick")
    public Person patrick() {
        return new Person("Patrick", 20);
    }

    /**
     * Бин Squidward
     */
    @Bean(name="squidward")
    public Person squidward() {
        return new Person("Squidward", 50);
    }
}
