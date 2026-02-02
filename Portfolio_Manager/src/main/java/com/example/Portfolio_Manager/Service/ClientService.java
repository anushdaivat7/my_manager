package com.example.Portfolio_Manager.Service;

import com.example.Portfolio_Manager.DTO.ClientDTO;
import com.example.Portfolio_Manager.Entity.Client;
import com.example.Portfolio_Manager.Repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public Client create(ClientDTO dto) {
        Client c = new Client();
        c.setName(dto.name);
        c.setRelationship(dto.relationship);
        return repo.save(c);
    }

    public List<Client> getAllClients() {
        return repo.findAll();
    }

    public Client getClientById(Long id) {
        return repo.findById(id).orElseThrow();
    }
}

