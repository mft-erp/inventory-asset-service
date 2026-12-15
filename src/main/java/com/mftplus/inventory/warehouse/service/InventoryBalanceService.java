package com.mftplus.inventory.warehouse.service;


import com.mftplus.inventory.warehouse.model.InventoryBalance;
import com.mftplus.inventory.warehouse.repository.InventoryBalanceRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت موجودی محصولات در انبارها (InventoryBalance).
 *
 * @see InventoryBalance
 * @see InventoryBalanceRepository
 * @since 1.0.0
 */
@Service
@Transactional
@RequiredArgsConstructor
public class InventoryBalanceService {

    private final InventoryBalanceRepository inventoryBalanceRepository;

    // region عملیات اصلی CRUD

    public InventoryBalance save(InventoryBalance inventoryBalance) {
        return inventoryBalanceRepository.save(inventoryBalance);
    }

    public List<InventoryBalance> saveAll(List<InventoryBalance> inventoryBalances) {
        return inventoryBalanceRepository.saveAll(inventoryBalances);
    }

    public InventoryBalance update(InventoryBalance inventoryBalance) {
        return inventoryBalanceRepository.save(inventoryBalance);
    }

    public List<InventoryBalance> updateAll(List<InventoryBalance> inventoryBalances) {
        return inventoryBalanceRepository.saveAll(inventoryBalances);
    }

    public void delete(UUID id) {
        inventoryBalanceRepository.deleteById(id);
    }

    public void deleteAllById(List<UUID> ids) {
        inventoryBalanceRepository.deleteAllById(ids);
    }

    // endregion

    // region جست‌وجوی عمومی

    @Transactional(readOnly = true)
    public InventoryBalance findById(UUID id) {
        return inventoryBalanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "InventoryBalance not found with id: " + id
                ));
    }

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAll() {
        return inventoryBalanceRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllAndPaging(int page, int size) {
        return inventoryBalanceRepository.findAll(PageRequest.of(page, size))
                .getContent();
    }

    // endregion

    // region جست‌وجو بر اساس انبار

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllByWarehouse_Id(UUID warehouseId) {
        return inventoryBalanceRepository.findAllByWarehouse_Id(warehouseId);
    }

    // endregion

    // region جست‌وجو بر اساس محصول

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllByProduct_Id(UUID productId) {
        return inventoryBalanceRepository.findAllByProduct_Id(productId);
    }

    // endregion

    // region جست‌وجو بر اساس انبار و محصول

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllByWarehouse_IdAndProduct_Id(
            UUID warehouseId,
            UUID productId
    ) {
        return inventoryBalanceRepository
                .findAllByWarehouse_IdAndProduct_Id(warehouseId, productId);
    }

    @Transactional(readOnly = true)
    public boolean existsByWarehouse_IdAndProduct_Id(
            UUID warehouseId,
            UUID productId
    ) {
        return inventoryBalanceRepository
                .existsByWarehouse_IdAndProduct_Id(warehouseId, productId);
    }

    // endregion

    // region جست‌وجو بر اساس مقدار موجودی

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllByQuantity(BigDecimal quantity) {
        return inventoryBalanceRepository.findAllByQuantity(quantity);
    }

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllByQuantityGreaterThan(BigDecimal quantity) {
        return inventoryBalanceRepository.findAllByQuantityGreaterThan(quantity);
    }

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllByQuantityLessThan(BigDecimal quantity) {
        return inventoryBalanceRepository.findAllByQuantityLessThan(quantity);
    }

    // endregion

    // region جست‌وجو بر اساس حداقل موجودی

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllByMinimumStock(BigDecimal minimumStock) {
        return inventoryBalanceRepository.findAllByMinimumStock(minimumStock);
    }

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllByMinimumStockGreaterThan(
            BigDecimal minimumStock
    ) {
        return inventoryBalanceRepository
                .findAllByMinimumStockGreaterThan(minimumStock);
    }

    // endregion

    // region جست‌وجو بر اساس انبار و موجودی

    @Transactional(readOnly = true)
    public List<InventoryBalance> findAllByWarehouse_IdAndQuantityLessThan(
            UUID warehouseId,
            BigDecimal quantity
    ) {
        return inventoryBalanceRepository
                .findAllByWarehouse_IdAndQuantityLessThan(warehouseId, quantity);
    }

    // endregion
}
