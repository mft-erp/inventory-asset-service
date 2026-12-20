package com.mftplus.inventory.asset.dto;

/**
 * اطلاعات مورد نیاز برای ثبت یا ویرایش دسته‌بندی دارایی.
 *
 * @param name نام دسته‌بندی
 */
public record AssetCategoryRequest(
        String name
) {
}