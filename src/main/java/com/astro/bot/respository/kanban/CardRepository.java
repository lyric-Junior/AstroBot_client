package com.astro.bot.respository.kanban;

import com.astro.bot.model.entitys.kanban.primary.Card;
import com.astro.bot.model.entitys.primary.notify.NotifyType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardRepository
    extends JpaRepository<Card, Integer> {

    List<Card> findByType(NotifyType type);
}
