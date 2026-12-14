package com.astro.bot.model.entitys.kanban.elements.blocks.list;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter @Setter
public class UnorderedList {

    private UUID id;

    private List<UnorderedListData> data;
}
