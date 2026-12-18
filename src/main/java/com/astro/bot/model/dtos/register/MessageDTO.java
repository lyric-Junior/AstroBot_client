package com.astro.bot.model.dtos.register;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class MessageDTO {

    private UUID id;

    private UUID chatId;

    private String message;
}
