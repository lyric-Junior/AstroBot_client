package com.astro.bot.repository.primary.notify;

import com.astro.bot.model.entitys.primary.notify.NotificationRead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationReadRepo
    extends JpaRepository<NotificationRead, Integer> {
}
