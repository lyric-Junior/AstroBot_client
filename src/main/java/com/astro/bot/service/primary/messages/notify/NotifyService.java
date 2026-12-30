package com.astro.bot.service.primary.messages.notify;

import com.astro.bot.model.dtos.primary.notify.NotifyDTO;
import com.astro.bot.model.entitys.primary.notify.Notification;
import com.astro.bot.model.entitys.primary.User;
import com.astro.bot.model.entitys.primary.notify.NotificationRead;
import com.astro.bot.model.entitys.primary.sample.UserRole;
import com.astro.bot.respository.kanban.*;
import com.astro.bot.respository.primary.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotifyService {

    @Autowired
    private NotificationRepo notifyRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ReferenceValidation refValidation;

    public Notification findById(Integer id) {
        return notifyRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found!"));
    }

    public List<NotifyDTO> listAll() {
        return notifyRepo.findAll()
                .stream()
                .map(this :: convertDTO)
                .collect(Collectors.toList());
    }

    public void notifyUser(Integer userId, NotifyDTO dto) {
        //Verify user
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("The user could not be found!"));
        boolean note = notifyRepo.existsById(dto.getId());

        //Verify for
        if (!note) {
            Notification newNote = new Notification();

            newNote.setOwner(user);
            newNote.setTitle(dto.getTitle());
            newNote.setDescription(dto.getDescription());
            newNote.setType(dto.getType());

            refValidation.areValid(dto.getReferences());

            newNote.setReferences(dto.getReferences());
            //Persist
            notifyRepo.save(newNote);
        }
    }

    //Exclude notification
    public void deleteNotify(Integer notifyId) {
        Notification dbNote = notifyRepo.findById(notifyId)
                .orElseThrow(() -> new IllegalArgumentException("The notification could not be found!"));

        notifyRepo.delete(dbNote);
    }

    //Notify all users
    public void notifyAllUsers(NotifyDTO dto) {
        //Validate references
        refValidation.areValid(dto.getReferences());

        Notification newNote = new Notification();

        newNote.setTitle(dto.getTitle());
        newNote.setDescription(dto.getDescription());
        newNote.setType(dto.getType());
        newNote.setOwner(null);
        newNote.setGroup(null);
        newNote.setReferences(dto.getReferences());

        notifyRepo.save(newNote);
    }

    //Notify all support team
    public void notifyAllGroup(NotifyDTO dto, UserRole group) {

        //Support users
        Notification notify = new Notification();
        notify.setTitle(dto.getTitle());
        notify.setDescription(dto.getDescription());
        notify.setType(dto.getType());
        notify.setGroup(group);
        notify.setOwner(null);

        //Validate
        refValidation.areValid(dto.getReferences());
        notify.setReferences(dto.getReferences());

        //PERSIST
        notifyRepo.save(notify);
    }

    //Mark as read
    public void markAsRead(List<Integer> notifyIds) {

        //Find all and then filter answer
        List<Notification> dbObjs = notifyRepo.findAllById(notifyIds);

        if (dbObjs.isEmpty()) {
            throw new IllegalArgumentException("Invalid data!");
        }

        Integer userId = (Integer) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("The user could not be found!"));

        dbObjs.forEach(obj -> {
            NotificationRead read = new NotificationRead();

            read.setNotification(obj);
            read.setUser(user);

        });
    }

    private NotifyDTO convertDTO(Notification notify) {
        NotifyDTO dto = new NotifyDTO();

        //Properties settings
        dto.setId(notify.getId());
        dto.setTitle(notify.getTitle());
        dto.setDescription(notify.getDescription());
        dto.setType(notify.getType());
        dto.setUserId(notify.getOwner().getId());

        return dto;
    }
}
