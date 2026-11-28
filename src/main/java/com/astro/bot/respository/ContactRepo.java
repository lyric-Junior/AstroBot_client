package com.astro.bot.respository;

import com.astro.bot.model.entitys.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactRepo
    extends JpaRepository<Contact, Long> {

    List<Contact> findByNome(String name);

    List<Contact> findByEmail(String email);

    List<Contact> findByCnpj(String cnpj);
}
