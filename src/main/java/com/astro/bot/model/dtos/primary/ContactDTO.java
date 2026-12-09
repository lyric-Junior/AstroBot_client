package com.astro.bot.model.dtos.primary;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class ContactDTO {

    private UUID id;

    private String number;

    private String email;
}
