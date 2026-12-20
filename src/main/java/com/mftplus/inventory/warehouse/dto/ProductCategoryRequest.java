package com.mftplus.inventory.warehouse.dto;

/**
 * اطلاعات مورد نیاز برای ثبت یا ویرایش دسته‌بندی محصول.
 *
 * @param name نام دسته‌بندی
 */
public record ProductCategoryRequest(
        String name
) {
}
