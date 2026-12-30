package com.astro.bot.model.dtos.meta.system.account_alert;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.List;

@Getter @Setter
public class AccountAlertEntryDTO {

    @NotNull
    private String WBId;

    @NotNull
    private Timestamp timestamp;

    private List<AccountAlertChangeDTO> changes;

}
