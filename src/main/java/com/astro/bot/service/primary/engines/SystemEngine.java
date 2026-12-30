package com.astro.bot.service.primary.engines;

import com.astro.bot.model.dtos.meta.message.MessageEntryDTO;
import com.astro.bot.model.dtos.meta.system.account_alert.AccountAlertChangeDTO;
import com.astro.bot.model.dtos.meta.system.account_alert.AccountAlertEntryDTO;
import com.astro.bot.model.dtos.meta.system.account_alert.AccountAlertValueDTO;
import com.astro.bot.model.dtos.meta.system.account_review.AccountReviewChange;
import com.astro.bot.model.dtos.meta.system.account_review.AccountReviewEntryDTO;
import com.astro.bot.model.dtos.primary.notify.NotifyDTO;
import com.astro.bot.model.entitys.primary.notify.NotifyType;
import com.astro.bot.model.entitys.primary.sample.UserRole;
import com.astro.bot.service.primary.messages.notify.NotifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.sql.Timestamp;
import java.time.Instant;

@Service
public class SystemEngine {

    @Autowired
    private NotifyService notifyService;

    @Autowired
    private ObjectMapper objectMapper;

    public void processAlert(MessageEntryDTO dto) {
        //Convert entry
        AccountAlertEntryDTO entry = objectMapper.convertValue(dto, AccountAlertEntryDTO.class);

        //Verify changes
        for (AccountAlertChangeDTO change : entry.getChanges()) {

            if (change == null || change.getField() != "account_alerts") {
                continue;
            }
            createNotify(change.getValue());
        }
    }

    public void processReview(MessageEntryDTO dto) {
        //Convert entry
        AccountReviewEntryDTO entry = objectMapper.convertValue(
                dto, AccountReviewEntryDTO.class
        );

        for (AccountReviewChange change : entry.getChanges()) {

            if (change == null || change.getField() != "account_review_update") {
                continue;
            }

        }
    }

    private void accountNotify(AccountAlertValueDTO value) {

        //Create notification
        NotifyDTO dto = new NotifyDTO();

        dto.setTitle();
        dto.setDescription(value.getAlertInfo().getAlertDescription());
        dto.setTimestamp(Timestamp.from(Instant.now()));

        switch (value.getAlertInfo().getAlertSeverity()) {
            case WARNING -> dto.setType(NotifyType.WARNING);
            case CRITICAL -> dto.setType(NotifyType.CRITICAL);
            default -> dto.setType(NotifyType.INFORMATIONAL);
        }
        notifyService.notifyAllGroup(dto, UserRole.DEVELOPER);
    }

}
