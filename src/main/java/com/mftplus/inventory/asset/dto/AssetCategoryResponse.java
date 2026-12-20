package com.mftplus.inventory.asset.dto;

import com.mftplus.inventory.asset.model.AssetCategory;

import java.util.UUID;

/**
 * پاسخ API برای اطلاعات دسته‌بندی دارایی.
 *
 * @param id شناسه دسته‌بندی
 * @param isDeleted وضعیت حذف منطقی
 * @param name نام دسته‌بندی
 */
public record AssetCategoryResponse(
        UUID id,
        boolean isDeleted,
        String name
) {
    public static AssetCategoryResponse from(AssetCategory assetCategory) {
        return new AssetCategoryResponse(
                assetCategory.getId(),
                assetCategory.isDeleted(),
                assetCategory.getName()
        );
    }
}