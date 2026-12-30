package com.astro.bot.model.dtos.meta.system.account_alert;

import com.astro.bot.model.dtos.meta.system.account_alert.types.EntityType;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AccountAlertValueDTO {

    @NotNull
    private EntityType entityType;

    @NotNull
    private String entityId;

    private AccountAlertInfoDTO alertInfo;
}
