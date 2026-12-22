package com.astro.bot.service.primary;

import com.astro.bot.model.entitys.primary.User;
import com.astro.bot.respository.primary.UserRepo;
import com.astro.bot.respository.specs.UserSpec;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    //User filtered and general listing
    public User findById(int id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("The user could not be found!"));
    }

    public List<User> findUsingFilter(String username, String numero, String email) {
        Specification<User> spec = Specification.unrestricted();

        if (username != null && !username.isBlank()) {
            spec = spec.and(
                    UserSpec.usernameContains(username)
            );
        }
        if (email != null && !email.isBlank()) {
            spec = spec.and(
                    UserSpec.emailContains(email)
            );
        }
        if (numero != null && !numero.isBlank()) {
            spec = spec.and(
                    UserSpec.numeroContains(numero)
            );
        }

        return userRepo.findAll(spec);
    }
}
