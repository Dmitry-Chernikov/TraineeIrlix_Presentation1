package com.irlix.app;

import org.springframework.context.annotation.*;
import java.util.List;

/**
 * Класс AppConfig основной класс конфигурации
 * @autor Дмитрий Черников
 */
@Configuration //Конфигурация класс приложения.
public class AppConfig {

    @Bean("headList")
    @Scope("prototype")
    public List<Head> newListHeads(){ //Головы
        return List.of(new Head(2,2),
                       new Head(3,3),
                       new Head(4,4));
    }

    @Bean ("head")
    @Scope("prototype")
    public Head head(int quantityOfEyes, int quantityOfEars) {
        return new Head(quantityOfEyes, quantityOfEars);
    }

    @Bean("hydra")
    public Hydra newHydra(){ //Гидра
      return new Hydra("Морская",newListHeads());
    }
}
