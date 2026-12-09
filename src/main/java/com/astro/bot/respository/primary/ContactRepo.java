package com.astro.bot.respository.primary;

import com.astro.bot.model.entitys.primary.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactRepo
    extends JpaRepository<Contact, Long> {

    List<Contact> findByNumberContaingIgnoreCase(String number);
}
