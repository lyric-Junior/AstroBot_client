package com.astro.bot.model.dtos.meta.system;

import com.astro.bot.model.dtos.meta.system.types.AccountEntityType;
import com.astro.bot.model.dtos.meta.system.types.AlertSeverity;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AccountAlertDTO {

    @NotNull
    private AccountEntityType entityType;

    @NotNull
    private String entityId;

    @NotNull
    private AlertSeverity alertSeverity;

    @NotNull
    private AlertType
}
