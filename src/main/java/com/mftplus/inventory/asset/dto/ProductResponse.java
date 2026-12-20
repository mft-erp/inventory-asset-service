package com.mftplus.inventory.asset.dto;

import com.mftplus.inventory.asset.model.Product;

import java.util.List;
import java.util.UUID;

/**
 * پاسخ API برای محصول مرتبط با دارایی‌ها.
 *
 * @param id شناسه محصول
 * @param isDeleted وضعیت حذف منطقی
 * @param assetIds شناسه دارایی‌های مرتبط
 */
public record ProductResponse(
        UUID id,
        boolean isDeleted,
        List<UUID> assetIds
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.isDeleted(),
                product.getAssets()
                        .stream()
                        .map(asset -> asset.getId())
                        .toList()
        );
    }
}