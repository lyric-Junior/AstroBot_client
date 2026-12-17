package com.astro.bot.model.dtos.kanban.blocks.list;

import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class AListItem extends ListDTO{

    private String index;

    @Valid
    private List<OLItem> items;
}
