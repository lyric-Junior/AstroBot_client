package com.astro.bot.model.entitys.kanban.elements.blocks.paragraph;

import com.astro.bot.model.entitys.kanban.elements.BlockData;
import com.astro.bot.model.entitys.kanban.elements.blocks.richtext.RichTextDTO;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter @Setter
public class ParagraphDataDTO  extends BlockData {

    @NotNull
    @Valid
    @Min(10)
    @Max(500)
    private List<RichTextDTO> body;
}
