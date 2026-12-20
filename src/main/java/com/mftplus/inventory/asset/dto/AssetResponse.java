package com.mftplus.inventory.asset.dto;

import com.mftplus.inventory.asset.enums.AssetStatus;
import com.mftplus.inventory.asset.model.Asset;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ API برای اطلاعات دارایی.
 *
 * @param id شناسه دارایی
 * @param isDeleted وضعیت حذف منطقی
 * @param assetTag کد شناسایی دارایی
 * @param name نام دارایی
 * @param serialNumber شماره سریال
 * @param acquisitionDate تاریخ خرید
 * @param acquisitionCost هزینه خرید
 * @param status وضعیت دارایی
 * @param categoryId شناسه دسته‌بندی
 * @param productId شناسه محصول
 * @param sourceId شناسه ردیف سند انبار مبدأ
 */
public record AssetResponse(
        UUID id,
        boolean isDeleted,
        String assetTag,
        String name,
        String serialNumber,
        LocalDate acquisitionDate,
        BigDecimal acquisitionCost,
        AssetStatus status,
        UUID categoryId,
        UUID productId,
        UUID sourceId
) {
    public static AssetResponse from(Asset asset) {
        return new AssetResponse(
                asset.getId(),
                asset.isDeleted(),
                asset.getAssetTag(),
                asset.getName(),
                asset.getSerialNumber(),
                asset.getAcquisitionDate(),
                asset.getAcquisitionCost(),
                asset.getStatus(),
                asset.getCategory().getId(),
                asset.getProduct() == null ? null : asset.getProduct().getId(),
                asset.getSource() == null ? null : asset.getSource().getId()
        );
    }
}