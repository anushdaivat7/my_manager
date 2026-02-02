package com.example.Portfolio_Manager.Repository;

import com.example.Portfolio_Manager.Entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset,Long> {
}
