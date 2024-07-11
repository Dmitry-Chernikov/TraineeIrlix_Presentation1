package com.irlix.app;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс AppConfig основной класс конфигурации
 * @autor Дмитрий Черников
 */
@Configuration //Конфигурация класс приложения.
public class AppConfig {

    @Bean("head")
    @Scope("prototype")
    public List<Head> newListHeads(){ //Головы
        List<Head> headList = new ArrayList<>(); // Список голов
        headList.add(new Head(2,2));
        headList.add(new Head(3,3));
        headList.add(new Head(4,4));
        return headList;
    }

    @Bean("hydra")
    @Scope("singleton")
    public Hydra newHydra(@Autowired List<Head> newListHeads){ //Гидра
      return new Hydra("Морская",newListHeads);
    }
}
