package com.astro.bot.respository;

import com.astro.bot.model.entitys.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UserRepo
    extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {

}
