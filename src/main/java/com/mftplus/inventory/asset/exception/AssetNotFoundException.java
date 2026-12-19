package com.mftplus.inventory.asset.exception;

import java.util.UUID;

/**
 * خطای پیدا نشدن دارایی.
 */
public class AssetNotFoundException extends RuntimeException {

    public AssetNotFoundException(UUID id) {
        super("Asset with id " + id + " not found");
    }

    public AssetNotFoundException(String message) {
        super(message);
    }
}
