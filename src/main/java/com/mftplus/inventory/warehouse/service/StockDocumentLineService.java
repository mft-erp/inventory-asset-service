package com.mftplus.inventory.warehouse.service;

import com.mftplus.inventory.warehouse.model.StockDocumentLine;
import com.mftplus.inventory.warehouse.repository.StockDocumentLineRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت ردیف‌های اسناد انبار (StockDocumentLine).
 *
 * @see StockDocumentLine
 * @see StockDocumentLineRepository
 * @since 1.0.0
 */
@Service
@Transactional
@RequiredArgsConstructor
public class StockDocumentLineService {

    private final StockDocumentLineRepository stockDocumentLineRepository;

    // region عملیات اصلی CRUD

    public StockDocumentLine save(StockDocumentLine stockDocumentLine) {
        return stockDocumentLineRepository.save(stockDocumentLine);
    }

    public List<StockDocumentLine> saveAll(List<StockDocumentLine> lines) {
        return stockDocumentLineRepository.saveAll(lines);
    }

    public StockDocumentLine update(StockDocumentLine stockDocumentLine) {
        return stockDocumentLineRepository.save(stockDocumentLine);
    }

    public List<StockDocumentLine> updateAll(List<StockDocumentLine> lines) {
        return stockDocumentLineRepository.saveAll(lines);
    }

    public void delete(UUID id) {
        stockDocumentLineRepository.deleteById(id);
    }

    public void deleteAllById(List<UUID> ids) {
        stockDocumentLineRepository.deleteAllById(ids);
    }

    // endregion

    // region جست‌وجوی عمومی

    @Transactional(readOnly = true)
    public StockDocumentLine findById(UUID id) {
        return stockDocumentLineRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "StockDocumentLine not found with id: " + id
                ));
    }

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAll() {
        return stockDocumentLineRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllAndPaging(int page, int size) {
        return stockDocumentLineRepository.findAll(PageRequest.of(page, size))
                .getContent();
    }

    // endregion

    // region جست‌وجو بر اساس سند انبار

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByStockDocument_Id(UUID stockDocumentId) {
        return stockDocumentLineRepository
                .findAllByStockDocument_Id(stockDocumentId);
    }

    // endregion

    // region جست‌وجو بر اساس محصول

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByProduct_Id(UUID productId) {
        return stockDocumentLineRepository.findAllByProduct_Id(productId);
    }

    // endregion

    // region جست‌وجو بر اساس سند و محصول

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByStockDocument_IdAndProduct_Id(
            UUID stockDocumentId,
            UUID productId
    ) {
        return stockDocumentLineRepository
                .findAllByStockDocument_IdAndProduct_Id(stockDocumentId, productId);
    }

    @Transactional(readOnly = true)
    public boolean existsByStockDocument_IdAndProduct_Id(
            UUID stockDocumentId,
            UUID productId
    ) {
        return stockDocumentLineRepository
                .existsByStockDocument_IdAndProduct_Id(stockDocumentId, productId);
    }

    // endregion

    // region جست‌وجو بر اساس مقدار کالا

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByQuantity(BigDecimal quantity) {
        return stockDocumentLineRepository.findAllByQuantity(quantity);
    }

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByQuantityGreaterThan(
            BigDecimal quantity
    ) {
        return stockDocumentLineRepository.findAllByQuantityGreaterThan(quantity);
    }

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByQuantityLessThan(
            BigDecimal quantity
    ) {
        return stockDocumentLineRepository.findAllByQuantityLessThan(quantity);
    }

    // endregion

    // region جست‌وجو بر اساس بهای واحد

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByUnitCost(BigDecimal unitCost) {
        return stockDocumentLineRepository.findAllByUnitCost(unitCost);
    }

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByUnitCostGreaterThan(
            BigDecimal unitCost
    ) {
        return stockDocumentLineRepository.findAllByUnitCostGreaterThan(unitCost);
    }

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByUnitCostLessThan(
            BigDecimal unitCost
    ) {
        return stockDocumentLineRepository.findAllByUnitCostLessThan(unitCost);
    }

    // endregion

    // region جست‌وجو بر اساس تاریخ سند

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByStockDocument_DocumentDate(
            LocalDate documentDate
    ) {
        return stockDocumentLineRepository
                .findAllByStockDocument_DocumentDate(documentDate);
    }

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllByStockDocument_DocumentDateBetween(
            LocalDate startDate,
            LocalDate endDate
    ) {
        return stockDocumentLineRepository
                .findAllByStockDocument_DocumentDateBetween(startDate, endDate);
    }

    // endregion
}
