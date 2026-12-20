package com.mj.microservice.core.command;

public interface CommandExecutor {

    <T extends Command<R>, R> R execute(T command);
}
