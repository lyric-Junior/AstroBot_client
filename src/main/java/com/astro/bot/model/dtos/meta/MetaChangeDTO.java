package com.astro.bot.model.dtos.meta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MetaChangeDTO(
        String field,
        MetaValueDTO value
) {}
