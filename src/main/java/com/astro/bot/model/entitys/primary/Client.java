package com.astro.bot.model.entitys.primary;

import com.astro.bot.model.entitys.primary.sample.ClientCt;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "clientes")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private int id;

    @Getter @Setter
    @Column(nullable = false)
    private ClientCt category;

    @Getter @Setter
    @Column(nullable = false, length = 50)
    private String name;

    @Getter @Setter
    @Column(nullable = false, length = 50)
    private String cnpj;

    @Getter @Setter
    private String email;

    @Getter @Setter
    private Date created_at;

    @Getter @Setter
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
    private Contact contact;
}
