package com.ty.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ty.entity.Asset;
import com.ty.service.AssetService;

@RestController
@RequestMapping("/assets")
public class AssetController {

    @Autowired
    private AssetService assetService;

    // CREATE
    @PostMapping
    public Asset createAsset(@RequestBody Asset asset) {
        return assetService.save(asset);
    }

    // GET ALL
    @GetMapping
    public List<Asset> getAll() {
        return assetService.getAllAsset();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return assetService.getAssetById(id);
    }

    // UPDATE
    @PatchMapping("/{id}")
    public Asset updateAsset(@PathVariable Long id, @RequestBody Asset asset) {
        return assetService.updateAssetById(asset, id);
    }

    // DELETE (SOFT DELETE)
    @DeleteMapping("/{id}")
    public String deleteAsset(@PathVariable Long id) {
        assetService.delete(id);
        return "Deleted";
    }
}