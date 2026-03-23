package com.ty.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ty.entity.Asset;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {

	List<Asset> findByDeletedFalse();

	Optional<Asset> findByAssetIdAndDeletedFalse(Long assetId);

}
