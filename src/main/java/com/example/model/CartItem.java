package com.example.model;

import jakarta.persistence.*;

@Entity
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private Product product;

    private int quantity;

    // ✅ New fields for selected options
    private String selectedRam;
    private String selectedStorage;
    private String selectedColor;
    private String selectedImage;

    public CartItem() {}

    public CartItem(String username, Product product, int quantity) {
        this.username = username;
        this.product = product;
        this.quantity = quantity;
    }

    // ✅ Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getSelectedRam() { return selectedRam; }
    public void setSelectedRam(String selectedRam) { this.selectedRam = selectedRam; }

    public String getSelectedStorage() { return selectedStorage; }
    public void setSelectedStorage(String selectedStorage) { this.selectedStorage = selectedStorage; }

    public String getSelectedColor() { return selectedColor; }
    public void setSelectedColor(String selectedColor) { this.selectedColor = selectedColor; }

    public String getSelectedImage() { return selectedImage; }
    public void setSelectedImage(String selectedImage) { this.selectedImage = selectedImage; }
}
