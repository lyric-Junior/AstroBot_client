package com.astro.bot.model.dtos.meta.system.account_alert;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AccountAlertChangeDTO {

    @NotNull
    private String field;

    private AccountAlertValueDTO value;

}
