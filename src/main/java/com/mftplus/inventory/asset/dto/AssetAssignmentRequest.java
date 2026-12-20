package com.mftplus.inventory.asset.dto;

import java.time.LocalDate;
import java.util.UUID;

/**
 * اطلاعات مورد نیاز برای ثبت یا ویرایش تخصیص دارایی.
 *
 * @param employeeId شناسه کارمند
 * @param departmentId شناسه دپارتمان
 * @param assignedByUserId شناسه کاربر تخصیص‌دهنده
 * @param assignedDate تاریخ تخصیص
 * @param returnedDate تاریخ بازگشت
 * @param description توضیحات
 * @param assetId شناسه دارایی
 */
public record AssetAssignmentRequest(
        UUID employeeId,
        UUID departmentId,
        UUID assignedByUserId,
        LocalDate assignedDate,
        LocalDate returnedDate,
        String description,
        UUID assetId
) {
}
