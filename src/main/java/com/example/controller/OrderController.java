package com.example.controller;

import com.example.model.CartItem;
import com.example.model.Order;
import com.example.model.OrderItem;
import com.example.repository.CartItemRepository;
import com.example.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private static final BigDecimal GST_RATE = new BigDecimal("0.12"); // 12%

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @PostMapping("/place")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> placeOrder(@RequestParam String username,
                                        @RequestParam String paymentId) {

        System.out.println("placeOrder called with username=" + username + ", paymentId=" + paymentId);

        List<CartItem> cartItems = cartItemRepository.findByUsername(username);

        if (cartItems.isEmpty()) {
            System.out.println("Cart empty for user: " + username);
            return ResponseEntity.badRequest().body("Cart is empty");
        }

        BigDecimal baseTotal = BigDecimal.ZERO;
        List<OrderItem> items = new ArrayList<>();
        for (CartItem ci : cartItems) {
            OrderItem oi = new OrderItem();
            oi.setProduct(ci.getProduct());
            oi.setQuantity(ci.getQuantity());

            oi.setSelectedRam(ci.getSelectedRam());
            oi.setSelectedStorage(ci.getSelectedStorage());
            oi.setSelectedColor(ci.getSelectedColor());
            oi.setSelectedImage(ci.getSelectedImage());

            items.add(oi);

            BigDecimal price = BigDecimal.valueOf(ci.getProduct().getPrice());
            BigDecimal qty = BigDecimal.valueOf(ci.getQuantity());
            baseTotal = baseTotal.add(price.multiply(qty));
        }

        BigDecimal gstAmount = baseTotal.multiply(GST_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal finalTotal = baseTotal.add(gstAmount).setScale(2, RoundingMode.HALF_UP);

        Order order = new Order();
        order.setUsername(username);
        order.setPaymentId(paymentId);
        order.setStatus("PLACED");

        order.setItems(items);
        order.setBaseAmount(baseTotal.doubleValue());
        order.setGstAmount(gstAmount.doubleValue());
        order.setTotalAmount(finalTotal.doubleValue());

        orderRepository.save(order);

        cartItemRepository.deleteAll(cartItems);

        return ResponseEntity.ok("Order placed successfully!");
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public List<Order> getUserOrders(@RequestParam String username) {
        return orderRepository.findByUsername(username);
    }
}
