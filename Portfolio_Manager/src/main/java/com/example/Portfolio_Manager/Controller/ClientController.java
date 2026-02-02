package com.example.Portfolio_Manager.Controller;

import com.example.Portfolio_Manager.DTO.ClientDTO;
import com.example.Portfolio_Manager.Entity.Client;
import com.example.Portfolio_Manager.Repository.ClientRepository;
import com.example.Portfolio_Manager.Service.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @PostMapping("/addClient")
    public Client createNew(@RequestBody ClientDTO dto){
        return  service.create(dto);
    }
    @GetMapping("/all")
    List<Client> getAllClient(){
        return service.getAllClients();
    }

    @GetMapping("/{id}")

    public Client getClientById(@PathVariable Long id){

        return service.getClientById(id);
    }
}
