package com.astro.bot.service.llm;

import com.astro.bot.model.dtos.llm.ModelAnswerRequest;
import com.astro.bot.model.dtos.meta.MetaMessageDTO;
import com.astro.bot.respository.register.ChatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatHandler {

    @Autowired
    private ChatRepo chatRepo;

    public

    public ModelAnswerRequest answerMessage(MetaMessageDTO metaMessageDTO) {

    }
}
