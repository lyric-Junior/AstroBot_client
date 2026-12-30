package com.astro.bot.service.primary.messages;

import com.astro.bot.model.dtos.primary.notify.NotifyDTO;
import com.astro.bot.model.dtos.primary.notify.ReferenceDTO;
import com.astro.bot.model.dtos.primary.notify.ReferenceType;
import com.astro.bot.model.dtos.primary.register.ChatDTO;
import com.astro.bot.model.entitys.primary.notify.Notification;
import com.astro.bot.model.entitys.primary.notify.NotifyType;
import com.astro.bot.model.entitys.primary.Client;
import com.astro.bot.model.entitys.primary.Contact;
import com.astro.bot.model.entitys.primary.sample.UserRole;
import com.astro.bot.model.entitys.primary.register.Chat;
import com.astro.bot.model.entitys.primary.register.ChatStatus;
import com.astro.bot.model.entitys.primary.register.Message;
import com.astro.bot.respository.primary.ClientRepo;
import com.astro.bot.respository.primary.ContactRepo;
import com.astro.bot.respository.primary.register.ChatRepo;
import com.astro.bot.service.primary.messages.notify.NotifyService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class ChatService {

    //Notification service
    @Autowired
    private NotifyService notifyService;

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
        chat.setStatus(ChatStatus.HUMAN_RESPONSE);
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
    private void askForHuman(UUID chatId, UserRole group) {
        //Verify for null string
        if (chatId.toString().isEmpty()) {
            throw new IllegalArgumentException("Invalid data!");
        }

        Chat chat = chatRepo.findById(chatId)
                .orElseThrow(() -> new IllegalArgumentException("The chat could not be "));
        //Create notify references
        ReferenceDTO index = new ReferenceDTO();

        index.setType(ReferenceType.CHAT);
        index.setReferenceId(chat.getId().toString());

        //Create notify
        Notification notify = new Notification();

        notify.setTitle("A support member is required to chat!");
        notify.setDescription("This chat requested for human support!");
        notify.setType(NotifyType.ACTION);
        notify.getReferences().add(index);

        //Verify for illegalState
        if (chat.getStatus() == ChatStatus.HUMAN_RESPONSE || chat.getStatus().equals(ChatStatus.BOT_PAUSED)) {
            chat.setStatus(ChatStatus.HUMAN_RESPONSE);
            notifyService.notifyAllGroup(converNoteDTO(notify), group);
        } else {
            throw new IllegalArgumentException("The chat is already waiting support!");
        }
    }

    //Status changing
    public void changeStatus(UUID chatId, ChatStatus status) {

        //Verify if chat exists
        Chat chat = findById(chatId);
    }

    //Private conversion method
    private NotifyDTO converNoteDTO(Notification note) {
        NotifyDTO dto = new NotifyDTO();

        dto.setId(note.getId());
        dto.setTitle(note.getTitle());
        dto.setDescription(note.getDescription());
        dto.setReferences(note.getReferences());
        dto.setType(note.getType());
        if (note.getOwner() != null) {
            dto.setUserId(note.getOwner().getId());
        }
        return dto;

    }
}
