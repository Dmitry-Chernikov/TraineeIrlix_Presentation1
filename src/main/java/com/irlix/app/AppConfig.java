package com.irlix.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

/**
 * Класс AppConfig основной класс конфигурации
 * @autor Дмитрий Черников
 */
@Configuration
public class AppConfig {
    @Bean("milk")
    public Product Dairy1(){ //Молоко
        return new Dairy("Молоко", 3);
    }
    @Bean("kefir")
    public Product Dairy2(){ //Молоко
        return new Dairy("Кефир", 3.2);
    }

    @Bean("sunflower_oil")
    public Product Herbal1(){ //Подсолнечное масло
        return new Herbal("Растительное масло", "Подсолнух");
    }
    @Bean("cucumber")
    public Product Herbal2(){ //Молоко
        return new Herbal("Огурцы", "Огурец");
    }

    @Bean("fridge")
    public Fridge Fridge() {
        return new Fridge("Stinol", 4);
    }
}
