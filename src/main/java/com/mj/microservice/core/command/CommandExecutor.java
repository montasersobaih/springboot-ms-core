package com.mj.microservice.core.command;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public final class CommandExecutor implements ApplicationContextAware {

    private ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

    @SuppressWarnings("unchecked")
    public <T extends Command<R>, R> R execute(T command) {
        String beanName = StringUtils.uncapitalize(command.handlerName());
        return ((CommandHandler<T, R>) applicationContext.getBean(beanName)).handle(command);
    }
}
