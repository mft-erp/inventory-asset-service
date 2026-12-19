package com.mftplus.inventory.asset.exception;

import java.util.UUID;

/**
 * خطای پیدا نشدن تخصیص دارایی.
 */
public class AssetAssignmentNotFoundException extends RuntimeException {

    public AssetAssignmentNotFoundException(UUID id) {
        super("AssetAssignment with id " + id + " not found");
    }

    public AssetAssignmentNotFoundException(String message) {
        super(message);
    }
}