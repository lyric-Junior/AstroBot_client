package com.astro.bot.model.dtos.kanban;

import com.astro.bot.model.entitys.kanban.elements.sample.BlockType;
import com.astro.bot.model.dtos.kanban.blocks.heading.HeadingDTO;
import com.astro.bot.model.dtos.kanban.blocks.list.ListDTO;
import com.astro.bot.model.dtos.kanban.blocks.paragraph.ParagraphDataDTO;
import com.astro.bot.model.dtos.kanban.blocks.todo.TodoDTO;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class BlockDTO {

    @NotNull
    private UUID id;

    @NotNull
    private BlockType type;

    @NotNull
    private UUID userId;

    @Valid
    private BlockDataDTO data;

    @Getter @Setter
    @JsonTypeInfo(
            use = JsonTypeInfo.Id.NAME,
            include = JsonTypeInfo.As.EXISTING_PROPERTY,
            property = "type"
    )
    @JsonSubTypes({
            @JsonSubTypes.Type(value = HeadingDTO.class, name = "HEADING"),
            @JsonSubTypes.Type(value = ParagraphDataDTO.class, name = "PARAGRAPH"),
            @JsonSubTypes.Type(value = ListDTO.class, name = "LIST"),
            @JsonSubTypes.Type(value = TodoDTO.class, name = "TODO")
    })
    public abstract static class BlockDataDTO {}
}
