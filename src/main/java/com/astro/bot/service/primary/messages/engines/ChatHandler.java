package com.astro.bot.service.primary.messages.engines;

import com.astro.bot.model.dtos.llm.ModelAnswerRequest;
import com.astro.bot.model.dtos.meta.message.MetaMessageDTO;
import com.astro.bot.model.entitys.primary.register.Chat;
import com.astro.bot.respository.primary.register.ChatRepo;
import com.astro.bot.service.primary.messages.NotifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ChatHandler {

    @Autowired
    private ChatRepo chatRepo;

    @Autowired
    private NotifyService notifyService;

    public ModelAnswerRequest answerMessage(MetaMessageDTO dto) {
        List<Chat> chatList = chatRepo.findByContactId(UUID.fromString(dto.from()));

        chatList.forEach(register -> {

            switch (register.getStatus()) {

                case BOT_PAUSED -> {
                    notifyService.notifyAll();
                }

                case CLOSED -> {

                }
            }
        });
    }
}
