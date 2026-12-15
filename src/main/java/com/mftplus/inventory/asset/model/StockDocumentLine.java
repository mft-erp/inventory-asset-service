package com.mftplus.inventory.asset.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * این کلاس اطلاعات ردیف سند انبار مرتبط با دارایی‌ها را نگهداری می‌کند.
 *
 * <p>هر ردیف سند انبار می‌تواند به چندین دارایی به‌عنوان
 * منبع ایجاد مرتبط باشد.
 *
 * <p>مالک رابطه با Asset کلاس Asset است.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity}
 * به ارث می‌برد.
 *
 * @author Mohadese Saeedi
 * @see Asset
 * @since 1.0.0
 */
@Entity
@Table(name = "stock_document_lines")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class StockDocumentLine extends BaseEntity {

    /**
     * دارایی‌های ایجادشده از این ردیف سند انبار.
     *
     * <p>هر ردیف سند می‌تواند به صفر یا چند دارایی مرتبط باشد.
     */
    @OneToMany(mappedBy = "source")
    @lombok.Builder.Default
    private List<Asset> assets = new ArrayList<>();
}