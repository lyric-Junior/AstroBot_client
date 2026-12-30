package com.astro.bot.model.dtos.primary.notify;

import com.astro.bot.model.entitys.primary.notify.NotifyType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.List;

@Getter @Setter
public class NotifyDTO {
    
    @NotNull
    private Integer id;

    private Integer userId;

    @NotNull
    private String title;

    @NotNull @NotEmpty
    private Timestamp timestamp;

    @Getter @Setter
    @NotNull
    private NotifyType type;

    @Getter @Setter
    @Valid
    private List<ReferenceDTO> references;

    @NotNull
    private String description;

}
