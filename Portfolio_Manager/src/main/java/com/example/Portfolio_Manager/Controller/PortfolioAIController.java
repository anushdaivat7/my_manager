package com.example.Portfolio_Manager.Controller;

import com.example.Portfolio_Manager.Entity.AIInsight;
import com.example.Portfolio_Manager.Repository.AIInsightRepository;
import com.example.Portfolio_Manager.Service.PortfolioAIService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ai/portfolio")
public class PortfolioAIController {

    private final PortfolioAIService service;
    private final AIInsightRepository repo;

    public PortfolioAIController(PortfolioAIService service,
                                 AIInsightRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    // 🔥 Generate new AI summary
    @PostMapping("/{clientId}")
    public AIInsight generate(@PathVariable Long clientId) {
        return service.generatePortfolioSummary(clientId);
    }

    // 📄 Get existing AI summaries
    @GetMapping("/{clientId}")
    public List<AIInsight> get(@PathVariable Long clientId) {
        return repo.findByReferenceTypeAndReferenceId("PORTFOLIO", clientId);
    }
}
