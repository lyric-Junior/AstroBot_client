package com.astro.bot.model.dtos.kanban.blocks.heading;

import com.astro.bot.model.dtos.kanban.BlockDTO;
import com.astro.bot.model.dtos.kanban.blocks.richtext.RichTextDTO;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class HeadingDTO extends BlockDTO.BlockDataDTO {

    @Max(3)
    @Min(0)
    private int level;

    private List<RichTextDTO> body;
}
