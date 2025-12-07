package com.soa.project.services.impl;

import com.soa.project.dto.OutOfStockProductDTO;
import com.soa.project.dto.ProductStatDTO;
import com.soa.project.metier.interfaces.IProductStatisticsMetier;
import com.soa.project.services.interfaces.IProductStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statistics/products")
@CrossOrigin(origins = "*")
public class ProductStatisticsServiceImpl implements IProductStatisticsService {

    @Autowired
    private IProductStatisticsMetier productStatisticsMetier;

    @Override
    @GetMapping("/best-selling")
    public ResponseEntity<List<ProductStatDTO>> getBestSellingProducts(
            @RequestParam(required = false, defaultValue = "10") Integer limit) {
        try {
            List<ProductStatDTO> stats = productStatisticsMetier.getBestSellingProducts(limit);
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @GetMapping("/best-selling/year/{year}")
    public ResponseEntity<List<ProductStatDTO>> getBestSellingProductsByYear(
            @PathVariable Integer year,
            @RequestParam(required = false, defaultValue = "10") Integer limit) {
        try {
            List<ProductStatDTO> stats = productStatisticsMetier.getBestSellingProductsByYear(year, limit);
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @GetMapping("/out-of-stock")
    public ResponseEntity<List<OutOfStockProductDTO>> getOutOfStockProducts() {
        try {
            List<OutOfStockProductDTO> products = productStatisticsMetier.getOutOfStockProducts();
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @GetMapping("/years")
    public ResponseEntity<List<Integer>> getAvailableYears() {
        try {
            List<Integer> years = productStatisticsMetier.getAvailableYears();
            return ResponseEntity.ok(years);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
