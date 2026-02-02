package com.example.Portfolio_Manager.Repository;


import com.example.Portfolio_Manager.Entity.AIInsight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AIInsightRepository extends JpaRepository<AIInsight, Long> {

    List<AIInsight> findByReferenceTypeAndReferenceId(String referenceType, Long referenceId);
}

