package com.soa.project.metier.impl;

import com.soa.project.dto.OutOfStockProductDTO;
import com.soa.project.dto.ProductStatDTO;
import com.soa.project.entities.Product;
import com.soa.project.metier.interfaces.IProductStatisticsMetier;
import com.soa.project.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductStatisticsMetierImpl implements IProductStatisticsMetier {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductStatDTO> getBestSellingProducts(Integer limit) {
        List<Object[]> results = productRepository.findBestSellingProducts();
        return results.stream()
            .limit(limit != null ? limit : results.size())
            .map(this::mapToProductStatDTO)
            .collect(Collectors.toList());
    }

    @Override
    public List<ProductStatDTO> getBestSellingProductsByYear(Integer year, Integer limit) {
        List<Object[]> results = productRepository.findBestSellingProductsByYear(year);
        return results.stream()
            .limit(limit != null ? limit : results.size())
            .map(this::mapToProductStatDTO)
            .collect(Collectors.toList());
    }

    @Override
    public List<OutOfStockProductDTO> getOutOfStockProducts() {
        List<Product> products = productRepository.findByStockQuantity(0);
        return products.stream()
            .map(this::mapToOutOfStockDTO)
            .collect(Collectors.toList());
    }

    @Override
    public List<Integer> getAvailableYears() {
        return productRepository.findDistinctYears();
    }

    private ProductStatDTO mapToProductStatDTO(Object[] row) {
        ProductStatDTO dto = new ProductStatDTO();
        dto.setProductId(((Number) row[0]).longValue());
        dto.setProductCode((String) row[1]);
        dto.setProductName((String) row[2]);
        dto.setCategoryName((String) row[3]);
        dto.setTotalQuantitySold(((Number) row[4]).longValue());
        dto.setTotalRevenue((BigDecimal) row[5]);
        return dto;
    }

    private OutOfStockProductDTO mapToOutOfStockDTO(Product product) {
        OutOfStockProductDTO dto = new OutOfStockProductDTO();
        dto.setId(product.getId());
        dto.setCode(product.getCode());
        dto.setName(product.getName());
        dto.setCategoryName(product.getCategory() != null ? product.getCategory().getLabel() : "N/A");
        dto.setUnitPrice(product.getUnitPrice());
        dto.setPurchaseDate(product.getPurchaseDate());
        return dto;
    }
}
