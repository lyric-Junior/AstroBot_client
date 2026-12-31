package com.astro.bot.repository.primary;

import com.astro.bot.model.entitys.primary.Client;
import com.astro.bot.service.security.hash.SearchHashService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepo
    extends JpaRepository<Client, Integer>, JpaSpecificationExecutor<Client> {

    Optional<Client> findByCpfHash(String cpf);
}
