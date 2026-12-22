package com.astro.bot.service.primary;

import com.astro.bot.model.dtos.primary.ClientDTO;
import com.astro.bot.model.entitys.primary.Client;
import com.astro.bot.respository.primary.ClientRepo;
import com.astro.bot.respository.primary.ContactRepo;
import com.astro.bot.respository.primary.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {

    @Autowired
    private ClientRepo clientRepo;

    @Autowired
    private ContactRepo contactRepo;

    private List<ClientDTO> listAll() {
        return clientRepo.findAll()
                .stream()
                .map(this :: convertClientDTO)
                .collect(Collectors.toList());
    }

//    public List<ClientDTO> filteredList(String name, String email, String CNPJ) {
//
//    }

    private ClientDTO convertClientDTO(Client client) {
        ClientDTO dto = new ClientDTO();

        dto.setId(client.getId());
        dto.setName(client.getName());
        dto.setCategory(client.getCategory());
        dto.setEmail(client.getEmail());

        return dto;
    }
}
