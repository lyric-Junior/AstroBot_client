package com.astro.bot.model.dtos.kanban.blocks.list;

import com.astro.bot.model.dtos.kanban.blocks.richtext.RichTextDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class OLItem {

    @NotNull
    private int index;

    @Valid
    private List<RichTextDTO> text;
 }
