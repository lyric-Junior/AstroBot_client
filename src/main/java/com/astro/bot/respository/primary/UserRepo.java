package com.astro.bot.respository.primary;

import com.astro.bot.model.entitys.primary.User;
import com.astro.bot.model.entitys.primary.sample.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo
    extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {

    List<User> findByRole(UserRole role);

    User findByEmail(String email);

}
