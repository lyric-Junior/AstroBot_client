package com.astro.bot.model.dtos.meta.system.account_alert;

import com.astro.bot.model.dtos.meta.system.account_alert.types.AlertSeverity;
import com.astro.bot.model.dtos.meta.system.account_alert.types.AlertStatus;
import com.astro.bot.model.dtos.meta.system.account_alert.types.AlertType;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AccountAlertInfoDTO {

    @NotNull
    private AlertSeverity alertSeverity;

    @NotNull
    private AlertStatus alertStatus;

    @NotNull
    private AlertType alertType;

    @NotNull
    private String alertDescription;

}
