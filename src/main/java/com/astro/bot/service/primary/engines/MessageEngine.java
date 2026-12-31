package com.astro.bot.service.primary.engines;

import com.astro.bot.model.dtos.llm.ModelAnswerRequest;
import com.astro.bot.model.dtos.meta.message.MessageChangeDTO;
import com.astro.bot.model.dtos.meta.message.MetaWebhookDTO;
import com.astro.bot.model.entitys.primary.register.Chat;
import com.astro.bot.repository.primary.register.ChatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MessageEngine {

    @Autowired
    private ChatRepo chatRepo;

    public void processMessage(MessageChangeDTO dto) {

    }

    public void qualifyAction(MetaWebhookDTO dto) {

    }
}
