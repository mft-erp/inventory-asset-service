package com.mftplus.inventory.asset.repository;

import com.mftplus.inventory.asset.model.AssetCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت دسته‌بندی دارایی‌ها ({@link AssetCategory}).
 *
 * @author Mohadese Saeedi
 * @since 1.0.0
 */
@Repository
public interface AssetCategoryRepository extends JpaRepository<AssetCategory, UUID> {

    // region جست‌وجو بر اساس نام

    Optional<AssetCategory> findByName(String name);

    boolean existsByName(String name);

    List<AssetCategory> findAllByNameContaining(String name);

    List<AssetCategory> findAllByNameContainingIgnoreCase(String name);

    // endregion

    // region جست‌وجو بر اساس دارایی‌های مرتبط

    List<AssetCategory> findAllByAssetsIsNotEmpty();

    List<AssetCategory> findAllByAssetsIsEmpty();

    // endregion
}

