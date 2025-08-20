package com.example.service;

import com.example.model.Product;
import com.example.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> list(String category, Boolean draft, String name, Double minPrice, Double maxPrice) {
        // naive filtering; controller can combine more precisely
        if (name != null && draft != null) {
            return repo.findByNameContainingIgnoreCaseAndDraft(name, draft);
        } else if (name != null) {
            return repo.findByNameContainingIgnoreCase(name);
        } else if (minPrice != null && maxPrice != null && draft != null) {
            return repo.findByPriceBetweenAndDraft(minPrice, maxPrice, draft);
        } else if (minPrice != null && maxPrice != null) {
            return repo.findByPriceBetween(minPrice, maxPrice);
        } else if (draft != null) {
            return repo.findByDraft(draft);
        } else if (category != null) {
            return repo.findAll().stream()
                    .filter(p -> category.equalsIgnoreCase(p.getCategory()))
                    .toList();
        }
        return repo.findAll();
    }

    public Product get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Product not found"));
    }

    public Product save(Product product) {
        if (product.getCreatedAt() == null) product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        return repo.save(product);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
