package com.astro.bot.respository.primary;

import com.astro.bot.model.entitys.primary.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ContactRepo
    extends JpaRepository<Contact, UUID> {

    List<Contact> findByNumberContaingIgnoreCase(String number);
}
