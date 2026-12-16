package com.astro.bot.model.dtos.kanban.blocks.paragraph;

import com.astro.bot.model.dtos.kanban.blocks.BlockDataDTO;
import com.astro.bot.model.dtos.kanban.blocks.richtext.RichTextDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class ParagraphDataDTO extends BlockDataDTO {

    @NotNull
    @Valid
    @Min(10)
    @Max(500)
    private List<RichTextDTO> body;
}
