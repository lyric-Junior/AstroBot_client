package com.astro.bot.service.primary.messages;

import com.astro.bot.model.dtos.primary.register.MessageDTO;
import com.astro.bot.model.entitys.primary.register.Chat;
import com.astro.bot.model.entitys.primary.register.Message;
import com.astro.bot.respository.primary.register.ChatRepo;
import com.astro.bot.respository.primary.register.MessageRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class MessageService {

    @Autowired
    private ChatRepo chatRepo;

    @Autowired
    private MessageRepo messageRepo;

    @Transactional
    private void addMessage(UUID chatId, List<MessageDTO> messages) {
        //Find Chat by id
        Chat chat = chatRepo.findById(chatId)
                .orElseThrow(() -> new IllegalArgumentException("The chat could not be found!"));

        if (chatId != chat.getContact().getId()) {
            throw new IllegalArgumentException("Invalid data!");
        }

        //Runs through all the objects and persist then
        messages.forEach(messageDTO -> {

            //Verify for already sent messages
            boolean alreadySent = messageDTO.getId() != null
                    && chat.getMessages().stream()
                    .anyMatch(message -> Objects.equals(
                            message.getId(),
                            messageDTO.getId()
                    ));
            //Add message to chat
            if (!alreadySent) {
                Message newMessage = new Message();
                newMessage.setMessage(messageDTO.getMessage());
                //Persist
                chat.addMessage(newMessage);
                chatRepo.save(chat);
            }
        });
    }

    public void removeMessage(UUID chatId, List<MessageDTO> messages) {
        Chat chat = chatRepo.findById(chatId)
                .orElseThrow(() -> new IllegalArgumentException("The chat could not be found!"));

        Set<UUID> messagesId = messages.stream()
                .map(MessageDTO::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        chat.getMessages().removeIf(message -> {
           if (messagesId.contains(message.getId())) {
               message.setChat(null);
               return true;
           }
           return false;
        });

    }
}
