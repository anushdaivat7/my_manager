package com.example.Portfolio_Manager.Service;

import com.example.Portfolio_Manager.DTO.AssetDTO;
import com.example.Portfolio_Manager.Entity.Asset;
import com.example.Portfolio_Manager.Repository.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {

    private final AssetRepository repo;

    public AssetService(AssetRepository repo) {
        this.repo = repo;
    }

    public Asset create(AssetDTO dto) {
        Asset a = new Asset();
        a.setAssetName(dto.assetName);
        a.setAssetType(dto.assetType);
        a.setExchange(dto.exchange);
        return repo.save(a);
    }

    public List<Asset> getAllAssets() {
        return repo.findAll();
    }

    public Asset getAssetById(Long id) {
        return repo.findById(id).orElseThrow();
    }
}


