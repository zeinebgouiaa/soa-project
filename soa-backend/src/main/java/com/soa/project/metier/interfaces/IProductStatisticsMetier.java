package com.soa.project.metier.interfaces;

import com.soa.project.dto.OutOfStockProductDTO;
import com.soa.project.dto.ProductStatDTO;
import java.util.List;

public interface IProductStatisticsMetier {
    List<ProductStatDTO> getBestSellingProducts(Integer limit);
    List<ProductStatDTO> getBestSellingProductsByYear(Integer year, Integer limit);
    List<OutOfStockProductDTO> getOutOfStockProducts();
    List<Integer> getAvailableYears();
}
