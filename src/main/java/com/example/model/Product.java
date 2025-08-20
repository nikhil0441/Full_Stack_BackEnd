package com.example.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name; // brand + model
  private Double price;
  private String category; // e.g., Smartphone, Laptop, TV, Smartwatch, Earbuds

  @Lob
  private String description;
  private String target;

  // Multi-select common options
  @ElementCollection
  @CollectionTable(name = "product_ram", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "ram_option")
  private List<String> ram = new ArrayList<>();

  @ElementCollection
  @CollectionTable(name = "product_storage", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "storage_option")
  private List<String> storage = new ArrayList<>();

  @ElementCollection
  @CollectionTable(name = "product_color", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "color_option")
  private List<String> color = new ArrayList<>();

  @ElementCollection
  @CollectionTable(name = "product_network", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "network_option")
  private List<String> network = new ArrayList<>();

  // Generic specs
  private String battery;
  private String display;
  private String camera; // smartphone

  // Laptop-specific
  private String gpu;
  private String ports;

  // Smartwatch-specific
  private String strapSize;
  private String waterResistance;
  private String batteryLife; // also used for earbuds

  // TV-specific
  private String screenSize;
  private String resolution;
  private String panelType;

  @ElementCollection
  @CollectionTable(name = "product_smart_features", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "smart_feature")
  private List<String> smartFeatures = new ArrayList<>();

  // Earbuds-specific
  @ElementCollection
  @CollectionTable(name = "product_features", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "feature")
  private List<String> features = new ArrayList<>();

  private Boolean wireless; // earbuds

  private String link;

  private boolean draft = false;

  @ElementCollection
  @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "image_url")
  private List<String> imageUrls = new ArrayList<>();

  private LocalDateTime createdAt = LocalDateTime.now();
  private LocalDateTime updatedAt = LocalDateTime.now();

  @PreUpdate
  public void preUpdate() {
    this.updatedAt = LocalDateTime.now();
  }

public void setCreatedAt(LocalDateTime now) {
	// TODO Auto-generated method stub
	
}

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public Double getPrice() {
	return price;
}

public void setPrice(Double price) {
	this.price = price;
}

public String getCategory() {
	return category;
}

public void setCategory(String category) {
	this.category = category;
}

public String getDescription() {
	return description;
}

public void setDescription(String description) {
	this.description = description;
}

public String getTarget() {
	return target;
}

public void setTarget(String target) {
	this.target = target;
}

public List<String> getRam() {
	return ram;
}

public void setRam(List<String> ram) {
	this.ram = ram;
}

public List<String> getStorage() {
	return storage;
}

public void setStorage(List<String> storage) {
	this.storage = storage;
}

public List<String> getColor() {
	return color;
}

public void setColor(List<String> color) {
	this.color = color;
}

public List<String> getNetwork() {
	return network;
}

public void setNetwork(List<String> network) {
	this.network = network;
}

public String getBattery() {
	return battery;
}

public void setBattery(String battery) {
	this.battery = battery;
}

public String getDisplay() {
	return display;
}

public void setDisplay(String display) {
	this.display = display;
}

public String getCamera() {
	return camera;
}

public void setCamera(String camera) {
	this.camera = camera;
}

public String getGpu() {
	return gpu;
}

public void setGpu(String gpu) {
	this.gpu = gpu;
}

public String getPorts() {
	return ports;
}

public void setPorts(String ports) {
	this.ports = ports;
}

public String getStrapSize() {
	return strapSize;
}

public void setStrapSize(String strapSize) {
	this.strapSize = strapSize;
}

public String getWaterResistance() {
	return waterResistance;
}

public void setWaterResistance(String waterResistance) {
	this.waterResistance = waterResistance;
}

public String getBatteryLife() {
	return batteryLife;
}

public void setBatteryLife(String batteryLife) {
	this.batteryLife = batteryLife;
}

public String getScreenSize() {
	return screenSize;
}

public void setScreenSize(String screenSize) {
	this.screenSize = screenSize;
}

public String getResolution() {
	return resolution;
}

public void setResolution(String resolution) {
	this.resolution = resolution;
}

public String getPanelType() {
	return panelType;
}

public void setPanelType(String panelType) {
	this.panelType = panelType;
}

public List<String> getSmartFeatures() {
	return smartFeatures;
}

public void setSmartFeatures(List<String> smartFeatures) {
	this.smartFeatures = smartFeatures;
}

public List<String> getFeatures() {
	return features;
}

public void setFeatures(List<String> features) {
	this.features = features;
}

public Boolean getWireless() {
	return wireless;
}

public void setWireless(Boolean wireless) {
	this.wireless = wireless;
}

public String getLink() {
	return link;
}

public void setLink(String link) {
	this.link = link;
}

public boolean isDraft() {
	return draft;
}

public void setDraft(boolean draft) {
	this.draft = draft;
}

public List<String> getImageUrls() {
	return imageUrls;
}

public void setImageUrls(List<String> imageUrls) {
	this.imageUrls = imageUrls;
}

public LocalDateTime getUpdatedAt() {
	return updatedAt;
}

public void setUpdatedAt(LocalDateTime updatedAt) {
	this.updatedAt = updatedAt;
}

public LocalDateTime getCreatedAt() {
	return createdAt;
}

  // Getters and setters (generate via IDE or Lombok)
  // ... omitted for brevity
  // You can also annotate with Lombok's @Data/@NoArgsConstructor/@AllArgsConstructor if available.
}
