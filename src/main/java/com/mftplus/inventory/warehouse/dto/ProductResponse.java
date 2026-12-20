package com.mftplus.inventory.warehouse.dto;

import com.mftplus.inventory.warehouse.model.Product;
import java.util.UUID;
/**
 * پاسخ API برای اطلاعات محصول.
 *
 * @param id شناسه محصول
 * @param isDeleted وضعیت حذف منطقی
 * @param sku شناسه اختصاصی کالا
 * @param name نام محصول
 * @param unit واحد اندازه‌گیری
 * @param trackAsAsset قابلیت ردیابی به‌عنوان دارایی
 * @param active وضعیت فعال بودن
 * @param categoryId شناسه دسته‌بندی
 */
public record ProductResponse(
        UUID id,
        boolean isDeleted,
        String sku,
        String name,
        String unit,
        Boolean trackAsAsset,
        Boolean active,
        UUID categoryId
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.isDeleted(),
                product.getSku(),
                product.getName(),
                product.getUnit(),
                product.getTrackAsAsset(),
                product.getActive(),
                product.getCategory().getId()
        );
    }
}