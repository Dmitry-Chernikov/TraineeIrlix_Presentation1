package com.irlix.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.io.IOException;

/**
 * Create by dmitry on 14.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 14.07.2024
 * @project : mvn-app
 * Класс GamaeApp
 */
public class GameApp {
    public static void main(String[] args) throws IOException {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(GameConfig.class); //инициализируем контекст приложения
        GameService gameService = context.getBean(GameService.class); //запускаем сервис игры
        gameService.startGame(); //запускаем игру
        context.close(); //закрываем контекст
    }

}
