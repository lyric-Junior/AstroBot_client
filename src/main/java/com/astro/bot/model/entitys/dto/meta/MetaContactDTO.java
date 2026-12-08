package com.astro.bot.model.entitys.dto.meta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MetaContactDTO(
        MetaProfileDTO profile,

        @JsonProperty("wa_id")
        String waId
) {}
