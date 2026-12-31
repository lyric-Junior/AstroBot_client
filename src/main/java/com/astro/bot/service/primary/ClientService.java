package com.astro.bot.service.primary;

import com.astro.bot.model.dtos.primary.ClientDTO;
import com.astro.bot.model.entitys.primary.Client;
import com.astro.bot.repository.primary.ClientRepo;
import com.astro.bot.repository.primary.ContactRepo;
import com.astro.bot.repository.specs.ClientSpec;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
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

    public List<ClientDTO> filteredList(String name, String email, String number) {

        //Create unrestriceted specification to client
        Specification<Client> spec = Specification.unrestricted();

        if (name != null && !name.isBlank()) {
            spec = spec.and(
                    ClientSpec.nameContains(name)
            );
        }
        if (email != null && !email.isBlank()){
            spec = spec.and(
                    ClientSpec.emailContains(email)
            );
        }
        if (number != null && !number.isBlank()) {
            spec = spec.and(
              ClientSpec.numberContains(number)
            );
        }

        return clientRepo.findAll(spec).stream().map(this::convertClientDTO).collect(Collectors.toList());
    }

    private ClientDTO convertClientDTO(Client client) {
        ClientDTO dto = new ClientDTO();

        dto.setId(client.getId());
        dto.setName(client.getName());
        dto.setCategory(client.getCategory());
        dto.setEmail(client.getEmail());

        return dto;
    }
}
