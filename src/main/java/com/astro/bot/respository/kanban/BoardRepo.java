package com.astro.bot.respository.kanban;

import com.astro.bot.model.entitys.kanban.primary.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardRepo
    extends JpaRepository<Board, Integer> {
}
