package com.astro.bot.model.dtos.meta.system.account_review;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class AccountReviewChange {

    @NotNull
    private String field;

    private AccountReviewValue value;
}
