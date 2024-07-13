package com.irlix.app;

import java.lang.annotation.*;

/**
 * Create by dmitry on 13.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 13.07.2024
 * @project : mvn-app
 * Annotation Init
 */
@Documented
@Inherited
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Init {
    boolean suppressWarnings() default true;
}
