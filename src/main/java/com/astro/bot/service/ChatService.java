package com.astro.bot.service;

import com.astro.bot.model.entitys.primary.User;
import com.astro.bot.model.entitys.register.Chat;
import com.astro.bot.respository.register.ChatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ChatService {

    @Autowired
    private ChatRepo chatRepo;

    public List<Chat> listAll() {
        return chatRepo.findAll();
    }

    public Chat findById(UUID id) {
        return chatRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Nenhum chat encontrado com esse id!"));
    }

    public List<Chat> findByUserId(UUID id) {
        if (id == null || !id.toString().equals("")) {
            throw new RuntimeException("Invalid id!");
        }

        return chatRepo.findBy
    }



}
