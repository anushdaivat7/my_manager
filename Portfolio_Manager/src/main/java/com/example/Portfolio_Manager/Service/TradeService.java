//package com.example.Portfolio_Manager.Service;
//
//
//import com.example.Portfolio_Manager.DTO.TradeDTO;
//import com.example.Portfolio_Manager.Entity.Trade;
//import com.example.Portfolio_Manager.Repository.AssetRepository;
//import com.example.Portfolio_Manager.Repository.ClientRepository;
//import com.example.Portfolio_Manager.Repository.TradeRepository;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.List;
//
//@Service
//public class TradeService {
//
//    private final TradeRepository tradeRepo;
//    private final ClientRepository clientRepo;
//    private final AssetRepository assetRepo;
//
//    public TradeService(TradeRepository tradeRepo,
//                        ClientRepository clientRepo,
//                        AssetRepository assetRepo) {
//        this.tradeRepo = tradeRepo;
//        this.clientRepo = clientRepo;
//        this.assetRepo = assetRepo;
//    }
//
////    public Trade createTrade(TradeDTO dto) {
////        Trade t = new Trade();
////        t.setClient(clientRepo.findById(dto.clientId).orElseThrow());
////        t.setAsset(assetRepo.findById(dto.assetId).orElseThrow());
////        t.setTradeType(dto.tradeType);
////        t.setPrice(dto.price);
////        t.setQuantity(dto.quantity);
////        t.setTradeDate(dto.tradeDate);
////        t.setTradeTime(dto.tradeTime);
////        return tradeRepo.save(t);
////    }
//public Trade createTrade(TradeDTO dto) {
//
//    if (dto.clientId == null) {
//        throw new RuntimeException("Client ID is required");
//    }
//
//    if (dto.assetId == null) {
//        throw new RuntimeException("Asset ID is required");
//    }
//
//    Trade t = new Trade();
//
//    t.setClient(
//            clientRepo.findById(dto.clientId)
//                    .orElseThrow(() ->
//                            new RuntimeException("Client not found with ID: " + dto.clientId)
//                    )
//    );
//
//    t.setAsset(
//            assetRepo.findById(dto.assetId)
//                    .orElseThrow(() ->
//                            new RuntimeException("Asset not found with ID: " + dto.assetId)
//                    )
//    );
//
//    t.setTradeType(dto.tradeType);
//    t.setPrice(dto.price);
//    t.setQuantity(dto.quantity);
//    t.setTradeDate(dto.tradeDate);
//    t.setTradeTime(dto.tradeTime);
//
//
//    t.setTradeDate(LocalDate.now());
//    t.setTradeTime(LocalTime.now());
//    return tradeRepo.save(t);
//}
//
//    public List<Trade> getAllTrades() {
//        return tradeRepo.findAll();
//    }
//
//
//    public List<Trade> getTradesByClient(Long clientId) {
//        return tradeRepo.findByClientId(clientId);
//    }
//}


//new


package com.example.Portfolio_Manager.Service;

import com.example.Portfolio_Manager.DTO.TradeDTO;
import com.example.Portfolio_Manager.DTO.TradeViewDTO;
import com.example.Portfolio_Manager.Entity.Asset;
import com.example.Portfolio_Manager.Entity.Client;
import com.example.Portfolio_Manager.Entity.Trade;
import com.example.Portfolio_Manager.Repository.AssetRepository;
import com.example.Portfolio_Manager.Repository.ClientRepository;
import com.example.Portfolio_Manager.Repository.TradeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TradeService {

    private final TradeRepository tradeRepository;
    private final ClientRepository clientRepository;
    private final AssetRepository assetRepository;

    public TradeService(TradeRepository tradeRepository,
                        ClientRepository clientRepository,
                        AssetRepository assetRepository) {
        this.tradeRepository = tradeRepository;
        this.clientRepository = clientRepository;
        this.assetRepository = assetRepository;
    }

    // ✅ CREATE TRADE
    public Trade createTrade(TradeDTO dto) {

        Client client = clientRepository.findById(dto.clientId)
                .orElseThrow(() ->
                        new RuntimeException("Client not found with ID: " + dto.clientId)
                );

        Asset asset = assetRepository.findById(dto.assetId)
                .orElseThrow(() ->
                        new RuntimeException("Asset not found with ID: " + dto.assetId)
                );

        Trade trade = new Trade();
        trade.setClient(client);
        trade.setAsset(asset);
        trade.setTradeType(dto.tradeType);
        trade.setPrice(dto.price);
        trade.setQuantity(dto.quantity);

        trade.setTradeDate(LocalDate.now());
        trade.setTradeTime(LocalTime.now());

        return tradeRepository.save(trade);
    }

    // ✅ JOINED DATA FOR DASHBOARD
    public List<TradeViewDTO> getTradesByClient(Long clientId) {

        List<Trade> trades = tradeRepository.findByClientId(clientId);

        return trades.stream()
                .map(trade -> {
                    TradeViewDTO dto = new TradeViewDTO();
                    dto.setTradeDate(trade.getTradeDate());
                    dto.setAssetId(trade.getAsset().getId());
                    dto.setAssetName(trade.getAsset().getAssetName());
                    dto.setAssetType(trade.getAsset().getAssetType());
                    dto.setTradeType(trade.getTradeType());
                    dto.setPrice(trade.getPrice());
                    dto.setQuantity(trade.getQuantity());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
