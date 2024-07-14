package com.irlix.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Create by dmitry on 14.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 14.07.2024
 * @project : mvn-app
 * Класс GameConfig
 */
@Configuration
@ComponentScan("com.irlix")
public class GameConfig {

    /** Создаём объект GameBoard */
    @Bean
    public GameBoard gameBoard() {
        return new GameBoard();
    }
}
