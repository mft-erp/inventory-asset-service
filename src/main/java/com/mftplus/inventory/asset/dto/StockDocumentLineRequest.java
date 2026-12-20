package com.mftplus.inventory.asset.dto;

import java.util.List;
import java.util.UUID;

/**
 * اطلاعات مورد نیاز برای ارتباط ردیف سند انبار با دارایی‌ها.
 *
 * @param assetIds شناسه دارایی‌های مرتبط
 */
public record StockDocumentLineRequest(
        List<UUID> assetIds
) {
}