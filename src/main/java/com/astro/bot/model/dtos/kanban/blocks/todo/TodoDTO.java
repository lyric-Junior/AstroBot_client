package com.astro.bot.model.dtos.kanban.blocks.todo;

import com.astro.bot.model.dtos.kanban.BlockDTO;
import com.astro.bot.model.dtos.kanban.blocks.richtext.RichTextDTO;
import com.astro.bot.model.entitys.primary.User;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class TodoDTO extends BlockDTO {

    @Valid
    private List<RichTextDTO> text;

    private User owner;

    private boolean mark;

}
