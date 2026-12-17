package com.astro.bot.model.dtos.kanban.blocks.list;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = OListData.class, name = "ORDERED"),
        @JsonSubTypes.Type(value = UListData.class, name = "UNORDERED"),
        @JsonSubTypes.Type(value = AListItem.class, name = "ALPHABETIC")
})
public abstract class ListDTO {

    @Getter @Setter
    private ListStyle type;
}
