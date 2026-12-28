package com.astro.bot.service.meta;

import com.astro.bot.service.messages.ChatService;
import com.astro.bot.service.messages.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatHandler {

    @Autowired
    private ChatService chatService;

    @Autowired
    private MessageService messageService;
}
