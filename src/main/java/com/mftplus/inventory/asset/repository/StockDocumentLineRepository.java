package com.mftplus.inventory.asset.repository;

import com.mftplus.inventory.asset.model.StockDocumentLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * مخزن دسترسی به ردیف‌های اسناد انبار مرتبط با دارایی‌ها
 * ({@link StockDocumentLine}).
 *
 * @author Mohadese Saeedi
 * @since 1.0.0
 */
@Repository
public interface StockDocumentLineRepository extends JpaRepository<StockDocumentLine, UUID> {
}