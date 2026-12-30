package com.astro.bot.service.llm;

import com.astro.bot.model.dtos.llm.GeneralContextDTO;
import com.astro.bot.model.dtos.meta.message.MessageEntryDTO;
import com.astro.bot.model.entitys.primary.register.Chat;
import com.astro.bot.respository.primary.register.ChatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ContextEngine {

    @Autowired
    private ChatRepo chatRepo;

    public GeneralContextDTO create(UUID chatId, MessageEntryDTO entry) {

        Chat chat = chatRepo.findById(chatId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid data!"));

        GeneralContextDTO dto = new GeneralContextDTO();

        dto.setIndexClient();
    }
}
