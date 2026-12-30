package com.astro.bot.model.dtos.meta.message;

import com.astro.bot.model.dtos.meta.message.received.MetaReceivedMessageDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MessageValueDTO(
        @JsonProperty("messaging_product")
        String messagingProduct,

        MessageMetadataDTO metadata,

        List<MessageContactsDTO> contacts,

        List<MetaReceivedMessageDTO> messages
) {}
