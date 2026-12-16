package com.astro.bot.model.dtos.kanban.blocks;

import com.astro.bot.model.dtos.kanban.blocks.richtext.RichTextDTO;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class HeadingDTO {

    @Max(3)
    @Min(0)
    private int level;

    private List<RichTextDTO> body;
}
