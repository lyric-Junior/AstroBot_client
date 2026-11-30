package com.astro.bot.respository;

import com.astro.bot.model.entitys.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactRepo
    extends JpaRepository<Contact, Long> {

    List<Contact> findByNumberContaingIgnoreCase(String number);

    List<Contact> findBy
}
