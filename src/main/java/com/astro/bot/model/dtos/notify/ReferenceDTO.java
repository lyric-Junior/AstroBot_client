package com.astro.bot.model.dtos.notify;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ReferenceDTO {

    @Enumerated(value = EnumType.STRING)
    private ReferenceType type;

    @NotNull
    private String referenceId;
}
