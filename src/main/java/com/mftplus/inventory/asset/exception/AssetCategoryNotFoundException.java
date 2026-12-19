package com.mftplus.inventory.asset.exception;

import java.util.UUID;

/**
 * خطای پیدا نشدن دسته‌بندی دارایی.
 */
public class AssetCategoryNotFoundException extends RuntimeException {

    public AssetCategoryNotFoundException(UUID id) {
        super("AssetCategory with id " + id + " not found");
    }

    public AssetCategoryNotFoundException(String message) {
        super(message);
    }
}
