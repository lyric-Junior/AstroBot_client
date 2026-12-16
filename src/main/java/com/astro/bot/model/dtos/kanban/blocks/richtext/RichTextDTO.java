package com.astro.bot.model.dtos.kanban.blocks.richtext;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class RichTextDTO {

    private String text;

    private List<MarkDTO> marks;
}
