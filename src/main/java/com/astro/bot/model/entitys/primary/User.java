package com.astro.bot.model.entitys.primary;

import com.astro.bot.model.entitys.kanban.primary.Board;
import com.astro.bot.model.entitys.notify.Notification;
import com.astro.bot.model.entitys.primary.sample.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private Integer id;

    @Getter @Setter
    @NotNull
    private String name;

    @Getter @Setter
    @NotNull
    private String cpf;

    @Getter @Setter
    @OneToMany(mappedBy = "owner")
    private List<Board> boards;

    @Getter @Setter
    @NotNull
    private UserRole role;

    @Getter @Setter
    @NotNull @NotBlank
    @Size(min = 11, max = 20)
    @Pattern(
            regexp = "^\\+[1-9]\\d{1,14}$",
            message = "Número de telefone inválido. Utilize o padrão internacional."
    )
    private String number;

    @Getter @Setter
    @OneToMany(mappedBy = "owner", cascade = CascadeType.PERSIST)
    private List<Notification> notifications;
}
