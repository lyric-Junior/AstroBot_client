package com.astro.bot.model.entitys.primary;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "contacts")
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @Getter @Setter
    @OneToOne(mappedBy = "contact")
    private Client client;

    @Getter @Setter
    private String number;

    @Getter @Setter
    private String email;

    @Getter @Setter
    private String cnpj;

    @Getter @Setter
    @OneToMany(mappedBy = "contato")
    private Set<Integer> chats = new HashSet<>();

}
