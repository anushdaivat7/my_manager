package com.example.Portfolio_Manager.Controller;

import com.example.Portfolio_Manager.DTO.TradeDTO;
import com.example.Portfolio_Manager.DTO.TradeViewDTO;
import com.example.Portfolio_Manager.Entity.Trade;
import com.example.Portfolio_Manager.Service.TradeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trades")
public class TradeController {

    private final TradeService service;

    public TradeController(TradeService service) {
        this.service = service;
    }

    @PostMapping("/addTarde")
    public Trade create(@RequestBody TradeDTO dto) {
        return service.createTrade(dto);
    }

    @GetMapping("/client/{clientId}")
    public List<TradeViewDTO> getTradesByClient(@PathVariable Long clientId) {
        return service.getTradesByClient(clientId);
    }
}


