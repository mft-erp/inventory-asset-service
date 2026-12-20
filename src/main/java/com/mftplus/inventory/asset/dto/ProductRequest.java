package com.mftplus.inventory.asset.dto;

import java.util.List;
import java.util.UUID;

/**
 * اطلاعات مورد نیاز برای ارتباط محصول با دارایی‌ها.
 *
 * @param assetIds شناسه دارایی‌های مرتبط
 */
public record ProductRequest(
        List<UUID> assetIds
) {
}