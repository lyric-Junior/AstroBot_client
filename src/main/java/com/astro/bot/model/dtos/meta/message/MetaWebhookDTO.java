package com.astro.bot.model.dtos.meta.message;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MetaWebhookDTO(
        String object,
        List<MessageEntryDTO> entry
) {}
