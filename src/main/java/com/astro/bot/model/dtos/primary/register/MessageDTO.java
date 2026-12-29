package com.astro.bot.model.dtos.primary.register;

import com.astro.bot.model.entitys.primary.Contact;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter @Setter
public class MessageDTO {

    private UUID id;

    private UUID chatId;

    private Contact contact;

    private LocalDateTime receivedAt;

    private String message;
}
