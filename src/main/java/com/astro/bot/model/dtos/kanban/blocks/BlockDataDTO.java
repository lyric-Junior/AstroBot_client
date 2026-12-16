package com.astro.bot.model.dtos.kanban.blocks;

import com.astro.bot.model.dtos.kanban.blocks.paragraph.ParagraphDataDTO;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ParagraphDataDTO.class, name = "paragraph"),
        @JsonSubTypes.Type(value = )
})
public abstract class BlockDataDTO {}
