package com.mj.microservice.core.command;

public interface Command<R> {

    default String handlerName() {
        return getClass().getSimpleName().concat("Handler");
    }
}
