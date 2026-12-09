package com.astro.bot.model.dtos.meta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MetaMessageDTO(
        String from,
        String id,
        String timestamp,
        String type,
        MetaTextDTO text
) {}
