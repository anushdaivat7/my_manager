package com.example.Portfolio_Manager.DTO;


import com.example.Portfolio_Manager.Entity.TradeType;

import java.time.LocalDate;
import java.time.LocalTime;

public class TradeDTO {
    public Long clientId;
    public Long assetId;
    public TradeType tradeType;
    public double price;
    public int quantity;
    public LocalDate tradeDate;
    public LocalTime tradeTime;
}
