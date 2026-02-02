package com.example.Portfolio_Manager.Controller;

import com.example.Portfolio_Manager.DTO.AssetDTO;
import com.example.Portfolio_Manager.Entity.Asset;
import com.example.Portfolio_Manager.Entity.Client;
import com.example.Portfolio_Manager.Repository.AssetRepository;
import com.example.Portfolio_Manager.Service.AssetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AssetController {

private final AssetService services;

    public AssetController(AssetService services) {
        this.services = services;
    }

    @GetMapping("/asset")
    public List<Asset> getAsset(){
        return services.getAllAssets();
    }

    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id){
        return services.getAssetById(id);
    }

@PostMapping("/addAsset")
    public  Asset adddNewAsset(@RequestBody AssetDTO asset){
        return services.create(asset);
}
}
