package com.example.Portfolio_Manager.Service;

import com.example.Portfolio_Manager.Entity.AIInsight;
import com.example.Portfolio_Manager.Entity.AssetType;
import com.example.Portfolio_Manager.Entity.Trade;
import com.example.Portfolio_Manager.Entity.TradeType;
import com.example.Portfolio_Manager.Repository.AIInsightRepository;
import com.example.Portfolio_Manager.Repository.TradeRepository;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PortfolioAIService {

    private final TradeRepository tradeRepo;
    private final AIInsightRepository aiRepo;
    private final RestTemplate restTemplate = new RestTemplate();

    public PortfolioAIService(TradeRepository tradeRepo,
                              AIInsightRepository aiRepo) {
        this.tradeRepo = tradeRepo;
        this.aiRepo = aiRepo;
    }

    public AIInsight generatePortfolioSummary(Long clientId) {

        List<Trade> trades = tradeRepo.findByClientId(clientId);

        double total = 0;
        double crypto = 0;
        double stock = 0;

        for (Trade t : trades) {
            if (t.getTradeType() == TradeType.BUY) {
                double value = t.getPrice() * t.getQuantity();
                total += value;

                if (t.getAsset().getAssetType() == AssetType.CRYPTO) {
                    crypto += value;
                } else {
                    stock += value;
                }
            }
        }

        String prompt = """
                Analyze the following investment portfolio and provide a concise summary.
                Do not predict prices.
                
                Total Investment: %f
                Crypto Investment: %f
                Stock/Other Investment: %f
                
                Explain diversification and risk level.
                """.formatted(total, crypto, stock);

        String aiText = callOllama(prompt);

        AIInsight insight = new AIInsight();
        insight.setReferenceType("PORTFOLIO");
        insight.setReferenceId(clientId);
        insight.setRiskLevel(crypto / total > 0.5 ? "HIGH" : "MEDIUM");
        insight.setInsightText(aiText);
        insight.setCreatedAt(LocalDateTime.now());

        return aiRepo.save(insight);
    }

    private String callOllama(String prompt) {

        String url = "http://localhost:11434/api/generate";

        Map<String, Object> body = new HashMap<>();
        body.put("model", "llama3");
        body.put("prompt", prompt);
        body.put("stream", false);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(body, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, entity, Map.class);

        Map responseBody = response.getBody();

        if (responseBody == null) {
            return "AI response unavailable";
        }

        return responseBody.get("response").toString();
    }

}

