package com.astro.bot.model.dtos.kanban;

import com.astro.bot.model.dtos.kanban.blocks.BlockDataDTO;
import com.astro.bot.model.entitys.kanban.sample.BlockType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class BlockDTO {

    @NotNull
    private UUID id;

    @NotNull
    private BlockType type;

    @Valid
    private BlockDataDTO data;
}
