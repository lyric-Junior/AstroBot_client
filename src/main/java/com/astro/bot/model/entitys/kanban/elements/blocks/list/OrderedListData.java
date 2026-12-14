package com.astro.bot.model.entitys.kanban.elements.blocks.list;

import com.astro.bot.model.entitys.kanban.elements.blocks.richtext.RichTextDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class OrderedListData {

    @Valid
    private boolean checked;

    @NotNull
    private List<RichTextDTO> body;
}
