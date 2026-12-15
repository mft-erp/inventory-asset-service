package com.mftplus.inventory.warehouse.service;

import com.mftplus.inventory.warehouse.enums.StockDocumentStatus;
import com.mftplus.inventory.warehouse.enums.StockDocumentType;
import com.mftplus.inventory.warehouse.model.StockDocument;
import com.mftplus.inventory.warehouse.repository.StockDocumentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت اسناد انبار (StockDocument).
 *
 * @see StockDocument
 * @see StockDocumentRepository
 * @since 1.0.0
 */
@Service
@Transactional
@RequiredArgsConstructor
public class StockDocumentService {

    private final StockDocumentRepository stockDocumentRepository;

    // region عملیات اصلی CRUD

    public StockDocument save(StockDocument stockDocument) {
        return stockDocumentRepository.save(stockDocument);
    }

    public List<StockDocument> saveAll(List<StockDocument> stockDocuments) {
        return stockDocumentRepository.saveAll(stockDocuments);
    }

    public StockDocument update(StockDocument stockDocument) {
        return stockDocumentRepository.save(stockDocument);
    }

    public List<StockDocument> updateAll(List<StockDocument> stockDocuments) {
        return stockDocumentRepository.saveAll(stockDocuments);
    }

    public void delete(UUID id) {
        stockDocumentRepository.deleteById(id);
    }

    public void deleteAllById(List<UUID> ids) {
        stockDocumentRepository.deleteAllById(ids);
    }

    // endregion

    // region جست‌وجوی عمومی

    @Transactional(readOnly = true)
    public StockDocument findById(UUID id) {
        return stockDocumentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "StockDocument not found with id: " + id
                ));
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAll() {
        return stockDocumentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllAndPaging(int page, int size) {
        return stockDocumentRepository.findAll(PageRequest.of(page, size))
                .getContent();
    }

    // endregion

    // region جست‌وجو بر اساس شماره سند

    @Transactional(readOnly = true)
    public StockDocument findByDocumentNumber(String documentNumber) {
        return stockDocumentRepository.findByDocumentNumber(documentNumber)
                .orElseThrow(() -> new EntityNotFoundException(
                        "StockDocument not found with document number: " + documentNumber
                ));
    }

    @Transactional(readOnly = true)
    public boolean existsByDocumentNumber(String documentNumber) {
        return stockDocumentRepository.existsByDocumentNumber(documentNumber);
    }

    // endregion

    // region جست‌وجو بر اساس نوع سند

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByType(StockDocumentType type) {
        return stockDocumentRepository.findAllByType(type);
    }

    // endregion

    // region جست‌وجو بر اساس وضعیت سند

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByStatus(StockDocumentStatus status) {
        return stockDocumentRepository.findAllByStatus(status);
    }

    // endregion

    // region جست‌وجو بر اساس نوع و وضعیت سند

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByTypeAndStatus(
            StockDocumentType type,
            StockDocumentStatus status
    ) {
        return stockDocumentRepository.findAllByTypeAndStatus(type, status);
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ سند

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByDocumentDate(LocalDate documentDate) {
        return stockDocumentRepository.findAllByDocumentDate(documentDate);
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByDocumentDateBetween(
            LocalDate startDate,
            LocalDate endDate
    ) {
        return stockDocumentRepository
                .findAllByDocumentDateBetween(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByOrderByDocumentDateDesc() {
        return stockDocumentRepository.findAllByOrderByDocumentDateDesc();
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByDocumentDateBetweenOrderByDocumentDateDesc(
            LocalDate startDate,
            LocalDate endDate
    ) {
        return stockDocumentRepository
                .findAllByDocumentDateBetweenOrderByDocumentDateDesc(startDate, endDate);
    }

    // endregion

    // region جست‌وجو بر اساس ایجادکننده سند

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByCreatedByUserId(UUID userId) {
        return stockDocumentRepository.findAllByCreatedByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByCreatedByUserIdAndStatus(
            UUID userId,
            StockDocumentStatus status
    ) {
        return stockDocumentRepository
                .findAllByCreatedByUserIdAndStatus(userId, status);
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByCreatedByUserIdAndType(
            UUID userId,
            StockDocumentType type
    ) {
        return stockDocumentRepository
                .findAllByCreatedByUserIdAndType(userId, type);
    }

    // endregion

    // region جست‌وجو بر اساس انبار مبدأ

    @Transactional(readOnly = true)
    public List<StockDocument> findAllBySourceWarehouse_Id(UUID warehouseId) {
        return stockDocumentRepository.findAllBySourceWarehouse_Id(warehouseId);
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllBySourceWarehouseIsNull() {
        return stockDocumentRepository.findAllBySourceWarehouseIsNull();
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllBySourceWarehouseIsNotNull() {
        return stockDocumentRepository.findAllBySourceWarehouseIsNotNull();
    }

    // endregion

    // region جست‌وجو بر اساس انبار مقصد

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByDestinationWarehouse_Id(UUID warehouseId) {
        return stockDocumentRepository.findAllByDestinationWarehouse_Id(warehouseId);
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByDestinationWarehouseIsNull() {
        return stockDocumentRepository.findAllByDestinationWarehouseIsNull();
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByDestinationWarehouseIsNotNull() {
        return stockDocumentRepository.findAllByDestinationWarehouseIsNotNull();
    }

    // endregion

    // region جست‌وجو بر اساس مبدأ و مقصد

    @Transactional(readOnly = true)
    public List<StockDocument> findAllBySourceWarehouse_IdAndDestinationWarehouse_Id(
            UUID sourceWarehouseId,
            UUID destinationWarehouseId
    ) {
        return stockDocumentRepository
                .findAllBySourceWarehouse_IdAndDestinationWarehouse_Id(
                        sourceWarehouseId,
                        destinationWarehouseId
                );
    }

    // endregion

    // region جست‌وجو بر اساس ردیف‌های سند

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByLinesIsNotEmpty() {
        return stockDocumentRepository.findAllByLinesIsNotEmpty();
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByLinesIsEmpty() {
        return stockDocumentRepository.findAllByLinesIsEmpty();
    }

    // endregion

    // region جست‌وجو بر اساس ترکیب فیلترها

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByStatusAndDocumentDateBetween(
            StockDocumentStatus status,
            LocalDate startDate,
            LocalDate endDate
    ) {
        return stockDocumentRepository
                .findAllByStatusAndDocumentDateBetween(status, startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByTypeAndDocumentDateBetween(
            StockDocumentType type,
            LocalDate startDate,
            LocalDate endDate
    ) {
        return stockDocumentRepository
                .findAllByTypeAndDocumentDateBetween(type, startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<StockDocument> findAllByTypeAndStatusAndDocumentDateBetween(
            StockDocumentType type,
            StockDocumentStatus status,
            LocalDate startDate,
            LocalDate endDate
    ) {
        return stockDocumentRepository
                .findAllByTypeAndStatusAndDocumentDateBetween(
                        type,
                        status,
                        startDate,
                        endDate
                );
    }

    // endregion
}