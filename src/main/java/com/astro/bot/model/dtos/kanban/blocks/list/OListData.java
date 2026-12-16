package com.astro.bot.model.dtos.kanban.blocks.list;


import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class OListData {

    @Valid
    private List<OLItem> items;
}
