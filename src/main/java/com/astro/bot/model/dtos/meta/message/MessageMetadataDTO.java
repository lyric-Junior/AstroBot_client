package com.astro.bot.model.dtos.meta.message;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MessageMetadataDTO(
        @JsonProperty("display_phone_number")
        String displayPhoneNumber,

        @JsonProperty("phone_number_id")
        String phoneNumberId
) {}