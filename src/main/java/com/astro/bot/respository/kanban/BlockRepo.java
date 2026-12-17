package com.astro.bot.respository.kanban;

import com.astro.bot.model.entitys.kanban.elements.Block;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BlockRepo
        extends JpaRepository<Block, UUID> {

}
