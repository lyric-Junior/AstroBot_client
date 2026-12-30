package com.astro.bot.model.dtos.meta.system.account_review;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AccountReviewValue {

    @NotNull
    private String decision;
}
