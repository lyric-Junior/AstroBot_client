package com.astro.bot.respository.primary.register;

import com.astro.bot.model.entitys.primary.register.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ChatRepo
    extends JpaRepository<Chat, UUID>, JpaSpecificationExecutor<Chat> {

    List<Chat> findByContactId(UUID id);

}
