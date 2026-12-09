package com.astro.bot.model.entitys.primary;

import com.astro.bot.model.entitys.kanban.primary.Board;
import com.astro.bot.model.entitys.primary.sample.UserRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private int id;

    @Getter @Setter
    private String name;

    @Getter @Setter
    private String cpf;

    @Getter @Setter
    @OneToMany(mappedBy = "owner")
    private Set<Board> boards = new HashSet<>();

    @Getter @Setter
    private UserRole role;

    @Getter @Setter
    private String number;
}
