package com.astro.bot.respository.primary.register;

import com.astro.bot.model.entitys.primary.register.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MessageRepo
    extends JpaRepository<Message, UUID>, JpaSpecificationExecutor<Message> {
}
