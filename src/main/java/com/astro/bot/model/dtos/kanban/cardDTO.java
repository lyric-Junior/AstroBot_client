package com.astro.bot.model.dtos.kanban;

import com.astro.bot.model.entitys.kanban.primary.CardContent;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class cardDTO {

    private UUID id;

    private CardContent cardContent;
}
