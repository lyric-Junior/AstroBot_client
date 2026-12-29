package com.astro.bot.model.dtos.primary.register;

import com.astro.bot.model.entitys.primary.register.ChatStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter @Setter
public class ChatDTO {

    private UUID id;

    private UUID contactId;

    private Integer clientId;

    @NotNull
    private ChatStatus status;

    @Valid
    private List<MessageDTO> messages;
}
