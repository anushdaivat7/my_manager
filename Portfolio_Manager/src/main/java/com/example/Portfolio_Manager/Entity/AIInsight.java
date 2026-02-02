package com.example.Portfolio_Manager.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class AIInsight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String referenceType; // TRADE / PORTFOLIO
    private Long referenceId;

    private String riskLevel;

    @Column(length = 2000)
    private String insightText;

    private LocalDateTime createdAt;
}
