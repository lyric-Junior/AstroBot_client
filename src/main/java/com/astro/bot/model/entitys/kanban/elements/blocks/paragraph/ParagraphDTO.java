package com.astro.bot.model.entitys.kanban.elements.blocks.paragraph;

import com.astro.bot.model.entitys.kanban.elements.BlockDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ParagraphDTO extends BlockDTO {

    @NotNull
    @Valid
    private ParagraphDTO data;
}
