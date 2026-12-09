package com.astro.bot.service;

import com.astro.bot.model.entitys.register.Chat;
import com.astro.bot.respository.register.ChatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    @Autowired
    private ChatRepo chatRepo;

}
