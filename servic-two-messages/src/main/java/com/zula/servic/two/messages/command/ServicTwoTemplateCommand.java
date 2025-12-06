package com.zula.servic.two.messages.command;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.zula.queue.core.ZulaCommand;
import com.zula.queue.core.ZulaPublish;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// This imports and annotations are needed, this model creates the queues.
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ZulaCommand
@ZulaPublish(service = "servic-two")
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServicTwoTemplateCommand {
    private String sampleField;
    private String exampleValue;
    private String createdAt;

    @Override
    public String toString() {
        return String.format("ServicTwoTemplateCommand[%s | %s | %s]", sampleField, exampleValue, createdAt);
    }
}
