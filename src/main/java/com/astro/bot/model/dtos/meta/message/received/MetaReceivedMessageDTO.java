package com.astro.bot.model.dtos.meta.message.received;

import com.astro.bot.model.dtos.meta.message.MessageTextDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MetaReceivedMessageDTO(
        String from,
        String id,
        String timestamp,
        String type,
        MessageTextDTO text
) {}
