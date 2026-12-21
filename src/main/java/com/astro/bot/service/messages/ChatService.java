package com.astro.bot.service.messages;

import com.astro.bot.model.dtos.register.ChatDTO;
import com.astro.bot.model.entitys.primary.Client;
import com.astro.bot.model.entitys.primary.Contact;
import com.astro.bot.model.entitys.register.Chat;
import com.astro.bot.model.entitys.register.Message;
import com.astro.bot.respository.primary.ClientRepo;
import com.astro.bot.respository.primary.ContactRepo;
import com.astro.bot.respository.register.ChatRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class ChatService {

    //Repositories injections
    @Autowired
    private ChatRepo chatRepo;
    @Autowired
    private ContactRepo contactRepo;
    @Autowired
    private ClientRepo clientRepo;

    //Always list all on top
    public List<Chat> listAll() {
        return chatRepo.findAll();
    }

    public Chat findById(UUID id) {
        return chatRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Nenhum chat encontrado com esse id!"));
    }

    //Valid search parameter UUID id
    public List<Chat> findByContactId(UUID id) {
        if (id == null || !id.toString().isEmpty()) {
            throw new RuntimeException("Invalid id!");
        }
        return chatRepo.findByContactId(id);
    }

    //Does not apply synthesis either responsible user
    public String openChat(ChatDTO dto) {

        if (!dto.getId().toString().isEmpty()) {
            throw new IllegalArgumentException("Invalid data!");
        }

        Contact contact = contactRepo.findById(dto.getContactId())
                .orElseThrow(() -> new IllegalArgumentException("The contact could not be found!"));

        Chat chat = new Chat();
        chat.setActive(true);
        chat.setContact(contact);

        if (!dto.getClientId().toString().isEmpty()) {
            //Verify if client exists
            Client client = clientRepo.findById(dto.getClientId())
                    .orElseThrow(() -> new IllegalArgumentException("The client could not be found!"));
            //Index registry as chat client
            chat.setClient(client);
        }

        if (!dto.getMessages().isEmpty()) {
            dto.getMessages().forEach(messageDTO -> {

                //Verify for already sent messages
                boolean alreadySent = messageDTO
                        .getId() != null &&
                        chat.getMessages().stream()
                                .anyMatch(message -> Objects.equals(
                                        message.getId(),
                                        messageDTO.getId()
                                ));
                if (!alreadySent) {
                    Message message = new Message();

                    message.setMessage(messageDTO.getMessage());
                    chat.addMessage(message);
                }

            });
        }

        //Persist changes
        chatRepo.save(chat);

        return "Chat successfully opened!";
    }

    @Transactional
    private void askForHuman(UUID chatId) {
        //Verify for null string
        if (chatId.toString().isEmpty()) {
            throw new IllegalArgumentException("Invalid data!");
        }

        Chat chat = chatRepo.findById(chatId)
                .orElseThrow(() -> new IllegalArgumentException("The chat could not be "));
        //Verify for illegalState
        if (chat.isActive() && chat.isAutomaticReponse()) {
            chat.setAutomaticReponse(false);

        }
    }




}
