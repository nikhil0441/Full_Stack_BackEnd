package com.example.model;

import jakarta.persistence.*;

@Entity
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    private Product product;

    private int quantity;

    private String selectedRam;
    private String selectedStorage;
    private String selectedColor;
    private String selectedImage;

    public Long getId() { return id; }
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
