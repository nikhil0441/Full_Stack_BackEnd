package com.example.controller;

import com.example.model.CartItem;
import com.example.model.Product;
import com.example.repository.CartItemRepository;
import com.example.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CartItemRepository cartItemRepository;

    @PostMapping("/add")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> addToCart(
            @RequestParam Long productId,
            @RequestParam int quantity,
            @RequestParam String username,
            @RequestParam(required = false) String selectedRam,
            @RequestParam(required = false) String selectedStorage,
            @RequestParam(required = false) String selectedColor,
            @RequestParam(required = false) String selectedImage) { // ✅ New param

        Product product = productRepository.findById(productId).orElseThrow();
        Optional<CartItem> existingOpt = cartItemRepository.findByUsernameAndProductId(username, productId);

        if (existingOpt.isPresent()) {
            CartItem existing = existingOpt.get();
            existing.setQuantity(existing.getQuantity() + quantity);
            existing.setSelectedRam(selectedRam);
            existing.setSelectedStorage(selectedStorage);
            existing.setSelectedColor(selectedColor);
            existing.setSelectedImage(selectedImage);
            cartItemRepository.save(existing);
        } else {
            CartItem item = new CartItem();
            item.setUsername(username);
            item.setProduct(product);
            item.setQuantity(quantity);
            item.setSelectedRam(selectedRam);
            item.setSelectedStorage(selectedStorage);
            item.setSelectedColor(selectedColor);
            item.setSelectedImage(selectedImage);
            cartItemRepository.save(item);
        }

        int cartCount = cartItemRepository.countByUsername(username);
        return ResponseEntity.ok(cartCount);
    }

    @GetMapping("/count")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getCartCount(@RequestParam String username) {
        int count = cartItemRepository.countByUsername(username);
        return ResponseEntity.ok(count);
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public List<CartItem> getUserCart(@RequestParam String username) {
        return cartItemRepository.findByUsername(username);
    }

    @PostMapping("/update")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> updateQuantity(@RequestParam Long id, @RequestParam int quantity) {
        CartItem item = cartItemRepository.findById(id).orElseThrow();
        if (quantity <= 0) {
            cartItemRepository.delete(item);
        } else {
            item.setQuantity(quantity);
            cartItemRepository.save(item);
        }
        return ResponseEntity.ok("Quantity updated");
    }

    @PostMapping("/checkout")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> checkout(@RequestParam String username) {
        List<CartItem> items = cartItemRepository.findByUsername(username);
        cartItemRepository.deleteAll(items);
        return ResponseEntity.ok("Checkout done!");
    }

    @PostMapping("/remove")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> removeCartItem(@RequestParam Long id) {
        cartItemRepository.deleteById(id);
        return ResponseEntity.ok("Item removed from cart");
    }
}
