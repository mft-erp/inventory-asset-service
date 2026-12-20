package com.mftplus.inventory.asset.dto;

import com.mftplus.inventory.asset.model.AssetAssignment;

import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ API برای اطلاعات تخصیص دارایی.
 *
 * @param id شناسه تخصیص
 * @param isDeleted وضعیت حذف منطقی
 * @param employeeId شناسه کارمند
 * @param departmentId شناسه دپارتمان
 * @param assignedByUserId شناسه کاربر تخصیص‌دهنده
 * @param assignedDate تاریخ تخصیص
 * @param returnedDate تاریخ بازگشت
 * @param description توضیحات
 * @param assetId شناسه دارایی
 */
public record AssetAssignmentResponse(
        UUID id,
        boolean isDeleted,
        UUID employeeId,
        UUID departmentId,
        UUID assignedByUserId,
        LocalDate assignedDate,
        LocalDate returnedDate,
        String description,
        UUID assetId
) {
    public static AssetAssignmentResponse from(AssetAssignment assetAssignment) {
        return new AssetAssignmentResponse(
                assetAssignment.getId(),
                assetAssignment.isDeleted(),
                assetAssignment.getEmployeeId(),
                assetAssignment.getDepartmentId(),
                assetAssignment.getAssignedByUserId(),
                assetAssignment.getAssignedDate(),
                assetAssignment.getReturnedDate(),
                assetAssignment.getDescription(),
                assetAssignment.getAsset().getId()
        );
    }
}
