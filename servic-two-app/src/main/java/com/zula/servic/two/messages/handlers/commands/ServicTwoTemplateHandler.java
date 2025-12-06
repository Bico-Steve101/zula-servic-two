package com.zula.servic.two.messages.handlers.commands;

import com.zula.servic.two.messages.command.ServicTwoTemplateCommand;
import com.zula.queue.core.BaseCommandHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Template handler showing how to connect the generated command to your business logic.
 */
@Slf4j
@Component
public class ServicTwoTemplateHandler extends BaseCommandHandler<ServicTwoTemplateCommand> {

    @Override
    public void processMessage(ServicTwoTemplateCommand command) {
        log.info("Handling template command for servic-two: {}", command);
        // TODO: add your domain logic here
    }
}
