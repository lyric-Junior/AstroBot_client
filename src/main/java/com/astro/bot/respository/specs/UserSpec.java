package com.astro.bot.respository.specs;

import com.astro.bot.model.entitys.primary.User;
import org.springframework.data.jpa.domain.Specification;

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

    public static Specification<User> numeroContains(String number) {
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("number")),
                        "%" + number.toLowerCase() + "%");
    }
}