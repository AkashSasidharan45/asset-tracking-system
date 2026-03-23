package com.ty.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.Asset;
import com.ty.repository.AssetRepository;

@Service
public class AssetService {

	@Autowired
	private AssetRepository assetRepository;

	// SAVE
	public Asset save(Asset asset) {
		return assetRepository.save(asset);
	}

	// GET ALL
	public List<Asset> getAllAsset() {
		return assetRepository.findByDeletedFalse();
	}

	// GET BY ID
	public Asset getAssetById(Long id) {

		Optional<Asset> asset = assetRepository.findByAssetIdAndDeletedFalse(id);

		if (asset.isPresent()) {
			return asset.get();
		}

		throw new RuntimeException("Asset not found");
	}

	// UPDATE
	public Asset updateAssetById(Asset asset, Long id) {

		Optional<Asset> assetList = assetRepository.findByAssetIdAndDeletedFalse(id);

		if (assetList.isPresent()) {

			Asset updateAsset = assetList.get();

			updateAsset.setAssetName(asset.getAssetName());
			updateAsset.setAssetStatus(asset.getAssetStatus());
			updateAsset.setAssetType(asset.getAssetType());

			return assetRepository.save(updateAsset);
		}

		throw new RuntimeException("Asset not found");
	}

	// SOFT DELETE
	public void delete(Long id) {

		Optional<Asset> asset = assetRepository.findByAssetIdAndDeletedFalse(id);

		if (asset.isPresent()) {

			Asset a = asset.get();
			a.setDeleted(true);
			assetRepository.save(a);

		} else {
			throw new RuntimeException("Asset not found");
		}
	}
}