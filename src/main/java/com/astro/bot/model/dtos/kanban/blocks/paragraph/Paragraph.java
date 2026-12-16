package com.astro.bot.model.dtos.kanban.blocks.paragraph;

import com.astro.bot.model.entitys.kanban.elements.Block;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Paragraph extends Block {

    @NotNull
    @Valid
    private Paragraph data;
}
