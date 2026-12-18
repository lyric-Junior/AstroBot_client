package com.astro.bot.model.dtos.register;

import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter @Setter
public class ChatDTO {

    private UUID id;

    private UUID contactId;

    private Integer clientId;

    @Valid
    private List<MessageDTO> messages;
}
