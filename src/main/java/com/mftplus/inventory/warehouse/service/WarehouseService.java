package com.mftplus.inventory.warehouse.service;

import com.mftplus.inventory.warehouse.model.Warehouse;
import com.mftplus.inventory.warehouse.repository.WarehouseRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت انبارها (Warehouse).
 *
 * @see Warehouse
 * @see WarehouseRepository
 * @since 1.0.0
 */
@Service
@Transactional
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    // region عملیات اصلی CRUD

    public Warehouse save(Warehouse warehouse) {
        return warehouseRepository.save(warehouse);
    }

    public List<Warehouse> saveAll(List<Warehouse> warehouses) {
        return warehouseRepository.saveAll(warehouses);
    }

    public Warehouse update(Warehouse warehouse) {
        return warehouseRepository.save(warehouse);
    }

    public List<Warehouse> updateAll(List<Warehouse> warehouses) {
        return warehouseRepository.saveAll(warehouses);
    }

    public void delete(UUID id) {
        warehouseRepository.deleteById(id);
    }

    public void deleteAllById(List<UUID> ids) {
        warehouseRepository.deleteAllById(ids);
    }

    // endregion

    // region جست‌وجوی عمومی

    @Transactional(readOnly = true)
    public Warehouse findById(UUID id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Warehouse not found with id: " + id
                ));
    }

    @Transactional(readOnly = true)
    public List<Warehouse> findAll() {
        return warehouseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Warehouse> findAllAndPaging(int page, int size) {
        return warehouseRepository.findAll(PageRequest.of(page, size))
                .getContent();
    }

    // endregion

    // region جست‌وجو بر اساس کد انبار

    @Transactional(readOnly = true)
    public Warehouse findByCode(String code) {
        return warehouseRepository.findByCode(code)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Warehouse not found with code: " + code
                ));
    }

    @Transactional(readOnly = true)
    public boolean existsByCode(String code) {
        return warehouseRepository.existsByCode(code);
    }

    // endregion

    // region جست‌وجو بر اساس نام انبار

    @Transactional(readOnly = true)
    public List<Warehouse> findAllByName(String name) {
        return warehouseRepository.findAllByName(name);
    }

    @Transactional(readOnly = true)
    public List<Warehouse> findAllByNameIgnoreCase(String name) {
        return warehouseRepository.findAllByNameIgnoreCase(name);
    }

    @Transactional(readOnly = true)
    public List<Warehouse> findAllByNameContainingIgnoreCase(String name) {
        return warehouseRepository.findAllByNameContainingIgnoreCase(name);
    }

    // endregion

    // region جست‌وجو بر اساس آدرس

    @Transactional(readOnly = true)
    public List<Warehouse> findAllByAddressContainingIgnoreCase(String address) {
        return warehouseRepository.findAllByAddressContainingIgnoreCase(address);
    }

    // endregion

    // region جست‌وجو بر اساس مدیر انبار

    @Transactional(readOnly = true)
    public List<Warehouse> findAllByManagerEmployeeId(UUID employeeId) {
        return warehouseRepository.findAllByManagerEmployeeId(employeeId);
    }

    @Transactional(readOnly = true)
    public boolean existsByManagerEmployeeId(UUID employeeId) {
        return warehouseRepository.existsByManagerEmployeeId(employeeId);
    }

    // endregion

    // region جست‌وجو بر اساس موجودی انبار

    @Transactional(readOnly = true)
    public List<Warehouse> findAllByInventoryBalancesIsNotEmpty() {
        return warehouseRepository.findAllByInventoryBalancesIsNotEmpty();
    }

    @Transactional(readOnly = true)
    public List<Warehouse> findAllByInventoryBalancesIsEmpty() {
        return warehouseRepository.findAllByInventoryBalancesIsEmpty();
    }

    // endregion

    // region جست‌وجو بر اساس اسناد انبار

    @Transactional(readOnly = true)
    public List<Warehouse> findAllBySourceDocumentsIsNotEmpty() {
        return warehouseRepository.findAllBySourceDocumentsIsNotEmpty();
    }

    @Transactional(readOnly = true)
    public List<Warehouse> findAllByDestinationDocumentsIsNotEmpty() {
        return warehouseRepository.findAllByDestinationDocumentsIsNotEmpty();
    }

    // endregion
}