package com.astro.bot.model.entitys.kanban.elements;

import com.astro.bot.model.entitys.kanban.elements.blocks.list.OrderedListDTO;
import com.astro.bot.model.entitys.kanban.elements.blocks.list.UnorderedList;
import com.astro.bot.model.entitys.kanban.elements.blocks.paragraph.ParagraphDataDTO;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ParagraphDataDTO.class, name = "paragraph"),
        @JsonSubTypes.Type(value = OrderedListDTO.class, name = "orderedList"),
        @JsonSubTypes.Type(value = UnorderedList.class, name = "unorderedList")
})
public abstract class BlockData {}
