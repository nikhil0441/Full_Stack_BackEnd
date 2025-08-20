package com.example.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.repository.OrderRepository;
import com.example.repository.ProductRepository;
import com.example.repository.UserRepository;

@RestController
@RequestMapping("/admin")
public class AdminStatsController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/stats")
    @PreAuthorize("hasRole('ADMIN')") // Ensure only admin access
    public ResponseEntity<?> getStats() {
        long totalUsers = userRepository.count();
        long totalProducts = productRepository.count();
        long totalOrders = orderRepository.count();
        Double totalProfit = orderRepository.getTotalProfit();
        if (totalProfit == null) totalProfit = 0D;

        return ResponseEntity.ok(new StatsResponse(totalUsers, totalProducts, totalOrders, totalProfit));
    }

    // DTO class for response
    public static class StatsResponse {
        private long totalUsers;
        private long totalProducts;
        private long totalOrders;
        private double totalProfit;

        public StatsResponse(long totalUsers, long totalProducts, long totalOrders, double totalProfit) {
            this.totalUsers = totalUsers;
            this.totalProducts = totalProducts;
            this.totalOrders = totalOrders;
            this.totalProfit = totalProfit;
        }
        // getters and setters
        public long getTotalUsers() { return totalUsers; }
        public long getTotalProducts() { return totalProducts; }
        public long getTotalOrders() { return totalOrders; }
        public double getTotalProfit() { return totalProfit; }
    }
}
