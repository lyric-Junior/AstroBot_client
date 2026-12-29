package com.astro.bot.model.dtos.meta.message;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MetaValueDTO(
        @JsonProperty("messaging_product")
        String messagingProduct,

        MetaMetadataDTO metadata,

        List<MetaContactDTO> contacts,

        List<MetaMessageDTO> messages
) {}
