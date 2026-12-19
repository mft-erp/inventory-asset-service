package com.mftplus.inventory.asset.service;


import com.mftplus.inventory.asset.model.StockDocumentLine;
import com.mftplus.inventory.asset.repository.StockDocumentLineRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * سرویس مدیریت ردیف‌های اسناد انبار (StockDocumentLine).
 *
 * این کلاس عملیات مدیریتی مربوط به ردیف‌های اسناد انبار را انجام می‌دهد
 * و عملیات دیتابیس را به StockDocumentLineRepository می‌سپارد.
 *
 * حذف ردیف سند به‌صورت نرم انجام می‌شود؛
 * یعنی مقدار فیلد deleted برابر true قرار می‌گیرد.
 *
 * @see StockDocumentLine
 * @see StockDocumentLineRepository
 */
@Service
@Transactional
public class StockDocumentLineService {

    // region زیرساخت

    private final StockDocumentLineRepository repository;

    public StockDocumentLineService(
            StockDocumentLineRepository repository
    ) {
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD

    public void save(StockDocumentLine stockDocumentLine) {
        repository.save(stockDocumentLine);
    }

    public List<StockDocumentLine> saveAll(
            Iterable<StockDocumentLine> stockDocumentLines
    ) {
        return repository.saveAll(stockDocumentLines);
    }

    public void update(StockDocumentLine stockDocumentLine) {
        repository.save(stockDocumentLine);
    }

    public List<StockDocumentLine> updateAll(
            Iterable<StockDocumentLine> stockDocumentLines
    ) {
        return repository.saveAll(stockDocumentLines);
    }

    /**
     * حذف نرم ردیف سند بر اساس شناسه.
     */
    public void delete(UUID id) {
        StockDocumentLine stockDocumentLine = findById(id);
        stockDocumentLine.setDeleted(true);
        repository.save(stockDocumentLine);
    }

    /**
     * حذف نرم چند ردیف سند بر اساس شناسه‌ها.
     */
    public void deleteAllById(Iterable<UUID> ids) {
        for (UUID id : ids) {
            delete(id);
        }
    }

    @Transactional(readOnly = true)
    public StockDocumentLine findById(UUID id) {
        return repository.findById(id)
                .filter(stockDocumentLine -> !stockDocumentLine.isDeleted())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "StockDocumentLine not found with id: " + id
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAll() {
        return repository.findAll()
                .stream()
                .filter(stockDocumentLine -> !stockDocumentLine.isDeleted())
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<StockDocumentLine> findAllAndPaging(int page, int size) {
        return repository.findAll(PageRequest.of(page, size))
                .getContent()
                .stream()
                .filter(stockDocumentLine -> !stockDocumentLine.isDeleted())
                .collect(Collectors.toList());
    }

    // endregion
}