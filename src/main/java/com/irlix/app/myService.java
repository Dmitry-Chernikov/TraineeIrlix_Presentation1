package com.irlix.app;

import java.lang.annotation.*;

/**
 * Create by dmitry on 13.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 13.07.2024
 * @project : mvn-app
 * Annotation myService
 */
@Documented
@Inherited
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface myService {
    String name();
    boolean lazyLoad() default false;
}