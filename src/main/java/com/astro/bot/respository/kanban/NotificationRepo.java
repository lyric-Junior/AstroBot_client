package com.astro.bot.respository.kanban;

import com.astro.bot.model.entitys.notify.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepo
    extends JpaRepository<Notification, Integer> {

}
