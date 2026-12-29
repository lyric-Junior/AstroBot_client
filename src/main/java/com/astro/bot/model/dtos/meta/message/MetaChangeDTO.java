package com.astro.bot.model.dtos.meta.message;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MetaChangeDTO(
        String field,
        MetaValueDTO value
) {}
