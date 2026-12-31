package com.astro.bot.repository.primary.notify;

import com.astro.bot.model.entitys.primary.notify.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationRepo
    extends JpaRepository<Notification, Integer> {

}
