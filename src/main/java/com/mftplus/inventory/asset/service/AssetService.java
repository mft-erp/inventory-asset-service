
package com.mftplus.inventory.asset.service;

import com.mftplus.inventory.asset.enums.AssetStatus;
import com.mftplus.inventory.asset.exception.AssetNotFoundException;
import com.mftplus.inventory.asset.model.Asset;
import com.mftplus.inventory.asset.repository.AssetRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت دارایی‌ها.
 *
 * این کلاس عملیات مدیریتی مربوط به دارایی‌ها را انجام می‌دهد
 * و عملیات دیتابیس را به AssetRepository می‌سپارد.
 *
 * مدیریت تراکنش:
 * تمام متدها به‌صورت پیش‌فرض تراکنشی هستند.
 * متدهای فقط خواندنی با readOnly مشخص شده‌اند.
 *
 * @see AssetRepository
 * @see Asset
 */
@Service
@Transactional
public class AssetService {

    // region زیرساخت

    private final AssetRepository repository;

    public AssetService(AssetRepository repository) {
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD

    public void save(Asset asset) {
        repository.save(asset);
    }

    public List<Asset> saveAll(Iterable<Asset> assets) {
        return repository.saveAll(assets);
    }

    public void update(Asset asset) {
        repository.save(asset);
    }

    public List<Asset> updateAll(Iterable<Asset> assets) {
        return repository.saveAll(assets);
    }

    /**
     * حذف منطقی دارایی با تغییر مقدار deleted.
     */
    public void delete(UUID id) {
        Asset asset = findById(id);
        asset.setDeleted(true);
        repository.save(asset);
    }

    public void deleteAllById(Iterable<UUID> ids) {
        for (UUID id : ids) {
            delete(id);
        }
    }

    @Transactional(readOnly = true)
    public Asset findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new AssetNotFoundException(id)
        );
    }

    @Transactional(readOnly = true)
    public List<Asset> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllAndPaging(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // endregion

    // region جست‌وجو بر اساس کد دارایی

    @Transactional(readOnly = true)
    public Asset findByAssetTag(String assetTag) {
        return repository.findByAssetTag(assetTag)
                .orElseThrow(() -> new AssetNotFoundException(
                        "Asset with tag " + assetTag + " not found"
                ));
    }

    @Transactional(readOnly = true)
    public boolean existsByAssetTag(String assetTag) {
        return repository.existsByAssetTag(assetTag);
    }

    // endregion

    // region جست‌وجو بر اساس نام

    @Transactional(readOnly = true)
    public List<Asset> findAllByName(String name) {
        return repository.findAllByName(name);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByNameContaining(String name) {
        return repository.findAllByNameContaining(name);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByNameContainingIgnoreCase(String name) {
        return repository.findAllByNameContainingIgnoreCase(name);
    }

    // endregion

    // region جست‌وجو بر اساس شماره سریال

    @Transactional(readOnly = true)
    public Asset findBySerialNumber(String serialNumber) {
        return repository.findBySerialNumber(serialNumber).orElseThrow(
                () -> new AssetNotFoundException(
                        "Asset with serial number " + serialNumber + " not found"
                )
        );
    }

    @Transactional(readOnly = true)
    public boolean existsBySerialNumber(String serialNumber) {
        return repository.existsBySerialNumber(serialNumber);
    }

    // endregion

    // region جست‌وجو بر اساس وضعیت دارایی

    @Transactional(readOnly = true)
    public List<Asset> findAllByStatus(AssetStatus status) {
        return repository.findAllByStatus(status);
    }

    // endregion

    // region جست‌وجو بر اساس دسته‌بندی

    @Transactional(readOnly = true)
    public List<Asset> findAllByCategoryId(UUID categoryId) {
        return repository.findAllByCategoryId(categoryId);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByCategoryName(String categoryName) {
        return repository.findAllByCategoryName(categoryName);
    }

    // endregion

    // region جست‌وجو بر اساس محصول

    @Transactional(readOnly = true)
    public List<Asset> findAllByProductId(UUID productId) {
        return repository.findAllByProductId(productId);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByProductIsNull() {
        return repository.findAllByProductIsNull();
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByProductIsNotNull() {
        return repository.findAllByProductIsNotNull();
    }

    // endregion

    // region جست‌وجو بر اساس سند ورودی

    @Transactional(readOnly = true)
    public List<Asset> findAllBySourceId(UUID sourceId) {
        return repository.findAllBySourceId(sourceId);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllBySourceIsNull() {
        return repository.findAllBySourceIsNull();
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllBySourceIsNotNull() {
        return repository.findAllBySourceIsNotNull();
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ تحصیل

    @Transactional(readOnly = true)
    public List<Asset> findAllByAcquisitionDate(LocalDate acquisitionDate) {
        return repository.findAllByAcquisitionDate(acquisitionDate);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByAcquisitionDateBetween(
            LocalDate startDate,
            LocalDate endDate) {
        return repository.findAllByAcquisitionDateBetween(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByAcquisitionDateBefore(LocalDate date) {
        return repository.findAllByAcquisitionDateBefore(date);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByAcquisitionDateAfter(LocalDate date) {
        return repository.findAllByAcquisitionDateAfter(date);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByOrderByAcquisitionDateDesc() {
        return repository.findAllByOrderByAcquisitionDateDesc();
    }

    // endregion

    // region جست‌وجو بر اساس هزینه تحصیل

    @Transactional(readOnly = true)
    public List<Asset> findAllByAcquisitionCost(BigDecimal acquisitionCost) {
        return repository.findAllByAcquisitionCost(acquisitionCost);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByAcquisitionCostGreaterThan(BigDecimal amount) {
        return repository.findAllByAcquisitionCostGreaterThan(amount);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByAcquisitionCostLessThan(BigDecimal amount) {
        return repository.findAllByAcquisitionCostLessThan(amount);
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByAcquisitionCostBetween(
            BigDecimal minCost,
            BigDecimal maxCost) {
        return repository.findAllByAcquisitionCostBetween(minCost, maxCost);
    }

    // endregion

    // region جست‌وجو بر اساس تخصیص

    @Transactional(readOnly = true)
    public List<Asset> findAllByAssignmentsIsNotEmpty() {
        return repository.findAllByAssignmentsIsNotEmpty();
    }

    @Transactional(readOnly = true)
    public List<Asset> findAllByAssignmentsIsEmpty() {
        return repository.findAllByAssignmentsIsEmpty();
    }

    // endregion
}
