package com.example.Portfolio_Manager.DTO;

import com.example.Portfolio_Manager.Entity.AssetType;
import com.example.Portfolio_Manager.Entity.TradeType;
import lombok.Data;

import java.time.LocalDate;
@Data

public class TradeViewDTO {

    private LocalDate tradeDate;
    private Long assetId;
    private String assetName;
    private AssetType assetType;
    private TradeType tradeType;
    private double price;
    private int quantity;
}
