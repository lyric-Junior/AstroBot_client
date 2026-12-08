package com.astro.bot.model.entitys.dto.meta;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MetaEntryDTO(
        String id,
        List<MetaChangeDTO> changes
) {}

