package com.astro.bot.model.dtos.primary;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UserDTO {

    private Integer id;

    @Size(min=5, max = 40)
    private String username;

    private String email;

    private String number;
}
