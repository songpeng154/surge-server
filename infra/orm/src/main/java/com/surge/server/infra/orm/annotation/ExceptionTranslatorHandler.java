package com.surge.server.infra.orm.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ExceptionTranslatorHandler {
    Class<? extends Exception> value();
}
