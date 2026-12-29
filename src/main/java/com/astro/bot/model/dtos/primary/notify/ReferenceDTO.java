package com.astro.bot.model.dtos.primary.notify;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ReferenceDTO {

    private ReferenceType type;

    @NotNull
    private String referenceId;
}
