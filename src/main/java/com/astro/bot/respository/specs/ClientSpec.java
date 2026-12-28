package com.astro.bot.respository.specs;

import com.astro.bot.model.entitys.primary.Client;
import org.springframework.data.jpa.domain.Specification;

public class ClientSpec {

    public static Specification<Client> nameContains(String name) {
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("name")),
                        "%" + name.toLowerCase() + "%");
    }

    public static Specification<Client> emailContains(String email) {
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("email")),
                        "%" + email.toLowerCase() + "%");
    }

    public static Specification<Client> numberContains(String number) {
        return (root, query, cb) ->
                cb.like(
                        root.join("contact").get("number"),
                        "%" + number + "%"
                );
    }

    public static Specification<Client> cpfContains(String cpf) {
        return (root, query, cb) ->
                cb.like(
                        cb.lower(root.get("cpf")),
                        "%" + cpf + "%");
    }
}
