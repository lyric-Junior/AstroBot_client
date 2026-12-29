package com.astro.bot.service.primary.messages.engines;

import com.astro.bot.model.dtos.llm.ModelAnswerRequest;
import com.astro.bot.model.dtos.meta.message.MetaChangeDTO;
import com.astro.bot.model.dtos.meta.message.MetaWebhookDTO;
import com.astro.bot.model.entitys.primary.register.Chat;
import com.astro.bot.respository.primary.register.ChatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MessageEngine {

    @Autowired
    private ChatRepo chatRepo;

    public ModelAnswerRequest processMessage(MetaChangeDTO dto) {

    }

    public ? qualifyAction(MetaWebhookDTO dto) {

        Chat chat =
    }
}
