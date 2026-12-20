package com.mftplus.inventory.warehouse.dto;

import com.mftplus.inventory.warehouse.model.ProductCategory;

import java.util.UUID;

/**
 * پاسخ API برای اطلاعات دسته‌بندی محصول.
 *
 * @param id شناسه دسته‌بندی
 * @param isDeleted وضعیت حذف منطقی
 * @param name نام دسته‌بندی
 */
public record ProductCategoryResponse(
        UUID id,
        boolean isDeleted,
        String name
) {
    public static ProductCategoryResponse from(ProductCategory productCategory) {
        return new ProductCategoryResponse(
                productCategory.getId(),
                productCategory.isDeleted(),
                productCategory.getName()
        );
    }
}
