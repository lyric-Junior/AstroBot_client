package com.astro.bot.model.dtos.kanban;

import com.astro.bot.model.entitys.kanban.sample.BlockType;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class BlockDTO {

    private UUID id;

    private UUID card_id;

    private BlockType blockType;
}
