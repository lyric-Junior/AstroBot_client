package com.astro.bot.model.entitys;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "clientes")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private Integer id;

    @Getter @Setter
    private ClientCt category;

    @Getter @Setter
    private String name;

    @Getter @Setter
    private String cnpj;

    @Getter @Setter
    private String email;

    @Getter @Setter
    private Date created_at;

    @Getter @Setter
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
    private Contact contact;
}
