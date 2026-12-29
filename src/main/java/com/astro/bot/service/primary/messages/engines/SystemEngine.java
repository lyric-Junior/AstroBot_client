package com.astro.bot.service.primary.messages.engines;

import com.astro.bot.model.dtos.meta.message.MetaChangeDTO;
import com.astro.bot.model.dtos.meta.system.AccountAlertDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SystemEngine {

    @Autowired
    public String processAlert(AccountAlertDTO dto) {

    }
}
