package com.soa.project.services.interfaces;

import com.soa.project.dto.OutOfStockProductDTO;
import com.soa.project.dto.ProductStatDTO;
import org.springframework.http.ResponseEntity;
import java.util.List;

public interface IProductStatisticsService {
    ResponseEntity<List<ProductStatDTO>> getBestSellingProducts(Integer limit);
    ResponseEntity<List<ProductStatDTO>> getBestSellingProductsByYear(Integer year, Integer limit);
    ResponseEntity<List<OutOfStockProductDTO>> getOutOfStockProducts();
    ResponseEntity<List<Integer>> getAvailableYears();
}
