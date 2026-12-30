package com.astro.bot.model.dtos.meta.system.account_review;

import com.astro.bot.model.dtos.meta.system.account_review.type.MetaReviewDecision;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.List;

@Getter @Setter
public class AccountReviewEntryDTO {

    @NotNull
    private String WAId;

    @NotNull
    private Timestamp timestamp;

    List<AccountReviewChange> changes;
}
