package com.astro.bot.respository.primary;

import com.astro.bot.model.entitys.primary.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ClientRepo
    extends JpaRepository<Client, Integer>, JpaSpecificationExecutor<Client> {


}
