package com.zula.servic.two.messages.publisher.command;

import com.zula.servic.two.messages.command.ServicTwoTemplateCommand;
import com.zula.queue.core.CommandPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Example publisher to mirror the admin-side publishing pattern.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ServicTwoTemplatePublisher {

    private final CommandPublisher commandPublisher;

    public void publish(ServicTwoTemplateCommand command) {
        log.info("Publishing template command for servic-two with sampleField={}", command.getSampleField());
        commandPublisher.sendCommand(command);
    }
}
