package com.mftplus.inventory.asset.service;

import com.mftplus.inventory.asset.exception.AssetAssignmentNotFoundException;
import com.mftplus.inventory.asset.model.AssetAssignment;
import com.mftplus.inventory.asset.repository.AssetAssignmentRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت تخصیص دارایی‌ها.
 *
 * این کلاس عملیات مربوط به تخصیص دارایی به کارکنان،
 * ثبت بازگشت دارایی و جست‌وجوی سوابق تخصیص را انجام می‌دهد.
 *
 * @see AssetAssignmentRepository
 * @see AssetAssignment
 */
@Service
@Transactional
public class AssetAssignmentService {

    // region زیرساخت

    private final AssetAssignmentRepository repository;

    public AssetAssignmentService(AssetAssignmentRepository repository) {
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD

    public void save(AssetAssignment assignment) {
        repository.save(assignment);
    }

    public List<AssetAssignment> saveAll(Iterable<AssetAssignment> assignments) {
        return repository.saveAll(assignments);
    }

    public void update(AssetAssignment assignment) {
        repository.save(assignment);
    }

    public List<AssetAssignment> updateAll(Iterable<AssetAssignment> assignments) {
        return repository.saveAll(assignments);
    }

    public void delete(UUID id) {
        AssetAssignment assignment = findById(id);
        assignment.setDeleted(true);
        repository.save(assignment);
    }

    public void deleteAllById(Iterable<UUID> ids) {
        for (UUID id : ids) {
            delete(id);
        }
    }

    @Transactional(readOnly = true)
    public AssetAssignment findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new AssetAssignmentNotFoundException(id)
        );
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllAndPaging(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // endregion

    // region جست‌وجو بر اساس دارایی

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByAssetId(UUID assetId) {
        return repository.findAllByAssetIdOrderByAssignedDateDesc(assetId);
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByAssetIdAndReturnedDateIsNull(UUID assetId) {
        return repository.findAllByAssetIdAndReturnedDateIsNull(assetId);
    }

    @Transactional(readOnly = true)
    public boolean existsByAssetIdAndReturnedDateIsNull(UUID assetId) {
        return repository.existsByAssetIdAndReturnedDateIsNull(assetId);
    }

    // endregion

    // region جست‌وجو بر اساس کارمند

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByEmployeeId(UUID employeeId) {
        return repository.findAllByEmployeeIdOrderByAssignedDateDesc(employeeId);
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByEmployeeIdAndReturnedDateIsNull(UUID employeeId) {
        return repository.findAllByEmployeeIdAndReturnedDateIsNull(employeeId);
    }

    // endregion

    // region جست‌وجو بر اساس واحد سازمانی

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByDepartmentId(UUID departmentId) {
        return repository.findAllByDepartmentId(departmentId);
    }

    // endregion

    // region جست‌وجو بر اساس تخصیص‌دهنده

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByAssignedByUserId(UUID userId) {
        return repository.findAllByAssignedByUserId(userId);
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ تخصیص

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByAssignedDate(LocalDate assignedDate) {
        return repository.findAllByAssignedDate(assignedDate);
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByAssignedDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByAssignedDateBetween(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByAssignedDateAfter(LocalDate date) {
        return repository.findAllByAssignedDateAfter(date);
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByAssignedDateBefore(LocalDate date) {
        return repository.findAllByAssignedDateBefore(date);
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ بازگشت

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByReturnedDateIsNull() {
        return repository.findAllByReturnedDateIsNull();
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByReturnedDateIsNotNull() {
        return repository.findAllByReturnedDateIsNotNull();
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByReturnedDate(LocalDate returnedDate) {
        return repository.findAllByReturnedDate(returnedDate);
    }

    @Transactional(readOnly = true)
    public List<AssetAssignment> findAllByReturnedDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByReturnedDateBetween(startDate, endDate);
    }

    // endregion
}
