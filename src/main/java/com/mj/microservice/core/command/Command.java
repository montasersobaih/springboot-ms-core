package com.mj.microservice.core.command;

import org.springframework.util.StringUtils;

public interface Command {

    default String getHandlerName() {
        return String.format("%sHandler", StringUtils.capitalize(getClass().getSimpleName()));
    }
}
