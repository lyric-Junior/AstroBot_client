package com.astro.bot.respository;

import com.astro.bot.model.entitys.User;
import org.springframework.data.jpa.domain.Specification;

import java.util.Locale;

public class UserSpec {

    public static Specification<User> emailContains(String email) {
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("email")),
                        "%" + email.toLowerCase() + "%");
    }

    public static Specification<User> usernameContains(String username) {
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("name")),
                        "%" + username.toLowerCase() + "%");
    }
}