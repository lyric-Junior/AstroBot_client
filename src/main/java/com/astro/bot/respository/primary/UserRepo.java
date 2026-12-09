package com.astro.bot.respository.primary;

import com.astro.bot.model.entitys.primary.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo
    extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {

    User findOneById(int id);
}
