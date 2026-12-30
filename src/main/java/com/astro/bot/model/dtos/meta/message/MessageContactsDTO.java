package com.astro.bot.model.dtos.meta.message;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MessageContactsDTO(
        MessageProfileDTO profile,

        @JsonProperty("wa_id")
        String waId
) {}
