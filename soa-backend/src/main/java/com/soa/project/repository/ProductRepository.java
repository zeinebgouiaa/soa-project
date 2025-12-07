package com.soa.project.repository;

import com.soa.project.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByStockQuantity(Integer stockQuantity);

    @Query("SELECT il.product.id, il.product.code, il.product.name, " +
           "il.product.category.label, SUM(il.quantity), SUM(il.quantity * il.unitPrice) " +
           "FROM InvoiceLine il " +
           "GROUP BY il.product.id, il.product.code, il.product.name, il.product.category.label " +
           "ORDER BY SUM(il.quantity) DESC")
    List<Object[]> findBestSellingProducts();

    @Query("SELECT il.product.id, il.product.code, il.product.name, " +
           "il.product.category.label, SUM(il.quantity), SUM(il.quantity * il.unitPrice) " +
           "FROM InvoiceLine il " +
           "WHERE YEAR(il.invoice.invoiceDate) = :year " +
           "GROUP BY il.product.id, il.product.code, il.product.name, il.product.category.label " +
           "ORDER BY SUM(il.quantity) DESC")
    List<Object[]> findBestSellingProductsByYear(@Param("year") Integer year);

    @Query("SELECT DISTINCT YEAR(i.invoiceDate) FROM Invoice i ORDER BY YEAR(i.invoiceDate) DESC")
    List<Integer> findDistinctYears();
}
