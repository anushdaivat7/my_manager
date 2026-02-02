package com.example.Portfolio_Manager.Repository;

import com.example.Portfolio_Manager.Entity.Trade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TradeRepository extends JpaRepository<Trade,Long> {
    List<Trade> findByClientId(Long clientId);
}
