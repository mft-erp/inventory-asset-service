package com.mftplus.inventory.asset.dto;

import com.mftplus.inventory.asset.enums.AssetStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * اطلاعات مورد نیاز برای ثبت یا ویرایش دارایی.
 *
 * @param assetTag کد شناسایی دارایی
 * @param name نام دارایی
 * @param serialNumber شماره سریال
 * @param acquisitionDate تاریخ خرید یا تحصیل
 * @param acquisitionCost هزینه خرید
 * @param status وضعیت دارایی
 * @param categoryId شناسه دسته‌بندی
 * @param productId شناسه محصول مرتبط
 * @param sourceId شناسه ردیف سند انبار مبدأ
 */
public record AssetRequest(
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
}
