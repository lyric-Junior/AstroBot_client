package com.astro.bot.model.dtos.notify;

import com.astro.bot.model.entitys.notify.NotifyType;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class NotifyDTO {
    
    @NotNull
    private Integer id;
    
    @NotNull
    private Integer userId;

    @NotNull
    private String title;

    @Getter @Setter
    @NotNull
    private NotifyType type;

    @Getter @Setter
    @Valid
    private List<ReferenceDTO> references;

    @NotNull
    private String description;

}
