package com.example.controller;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.model.Product;
import com.example.repository.ProductRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/admin/products")
public class ProductController {

  @Autowired private ProductRepository productRepository;
  @Autowired private Cloudinary cloudinary;
  @Autowired private ObjectMapper mapper;

  private List<String> uploadImages(MultipartFile[] images) throws IOException {
    List<String> imageUrls = new ArrayList<>();
    if (images != null) {
      for (MultipartFile image : images) {
        if (image.isEmpty()) continue;
        Map uploadResult =
            cloudinary.uploader().upload(image.getBytes(), ObjectUtils.asMap("folder", "ecommerce_products"));
        imageUrls.add((String) uploadResult.get("secure_url"));
      }
    }
    return imageUrls;
  }

  private List<String> asStringList(Object obj) {
    if (obj instanceof List) {
      List<?> raw = (List<?>) obj;
      List<String> out = new ArrayList<>();
      for (Object o : raw) {
        if (o != null) out.add(o.toString());
      }
      return out;
    }
    return new ArrayList<>();
  }

  private void applyPayloadToProduct(Product product, Map<String, Object> payload) {
    String brand = (String) payload.getOrDefault("brand", "");
    String model = (String) payload.getOrDefault("model", "");
    if (!brand.isBlank() && !model.isBlank()) {
      product.setName(brand + " " + model);
    } else if (payload.get("name") != null) {
      product.setName(payload.get("name").toString());
    }

    if (payload.get("price") != null) {
      try {
        product.setPrice(Double.valueOf(payload.get("price").toString()));
      } catch (Exception ignored) {}
    }

    if (payload.get("category") != null) product.setCategory(payload.get("category").toString());
    if (payload.get("description") != null) product.setDescription(payload.get("description").toString());
    if (payload.get("target") != null) product.setTarget(payload.get("target").toString());

    product.setRam(asStringList(payload.get("ram")));
    product.setStorage(asStringList(payload.get("storage")));
    product.setColor(asStringList(payload.get("color")));
    product.setNetwork(asStringList(payload.get("network")));

    if (payload.get("battery") != null) product.setBattery(payload.get("battery").toString());
    if (payload.get("display") != null) product.setDisplay(payload.get("display").toString());
    if (payload.get("camera") != null) product.setCamera(payload.get("camera").toString());
    if (payload.get("gpu") != null) product.setGpu(payload.get("gpu").toString());
    if (payload.get("ports") != null) product.setPorts(payload.get("ports").toString());
    if (payload.get("strapSize") != null) product.setStrapSize(payload.get("strapSize").toString());
    if (payload.get("waterResistance") != null)
      product.setWaterResistance(payload.get("waterResistance").toString());
    if (payload.get("batteryLife") != null) product.setBatteryLife(payload.get("batteryLife").toString());
    if (payload.get("screenSize") != null) product.setScreenSize(payload.get("screenSize").toString());
    if (payload.get("resolution") != null) product.setResolution(payload.get("resolution").toString());
    if (payload.get("panelType") != null) product.setPanelType(payload.get("panelType").toString());

    List<String> smartFeatures = asStringList(payload.get("smartFeatures"));
    if (!smartFeatures.isEmpty()) product.setSmartFeatures(smartFeatures);

    List<String> features = asStringList(payload.get("features"));
    if (!features.isEmpty()) product.setFeatures(features);

    if (payload.get("wireless") != null) {
      product.setWireless(Boolean.valueOf(payload.get("wireless").toString()));
    }

    if (payload.get("link") != null) product.setLink(payload.get("link").toString());

    if (payload.get("draft") != null) {
      product.setDraft(Boolean.parseBoolean(payload.get("draft").toString()));
    }
  }

  // CREATE / SAVE (draft toggle via param or payload)
  @PostMapping
  public ResponseEntity<?> createProduct(
      @RequestPart("payload") String payloadJson,
      @RequestParam(value = "draft", required = false) Boolean draftParam,
      @RequestParam(value = "images", required = false) MultipartFile[] images
  ) throws IOException {

    Map<String, Object> payload = mapper.readValue(payloadJson, Map.class);
    Product product = new Product();
    applyPayloadToProduct(product, payload);

    // draft precedence
    if (draftParam != null) {
      product.setDraft(draftParam);
    } else if (payload.get("draft") != null) {
      product.setDraft(Boolean.parseBoolean(payload.get("draft").toString()));
    } else {
      product.setDraft(false);
    }

    if (images != null) {
      product.setImageUrls(uploadImages(images));
    }

    product.setCreatedAt(LocalDateTime.now());
    product.setUpdatedAt(LocalDateTime.now());
    productRepository.save(product);
    return ResponseEntity.ok(product);
  }

  // LIST with filtering
  @GetMapping
  public ResponseEntity<?> list(
      @RequestParam(required = false) String category,
      @RequestParam(required = false) Boolean draft,
      @RequestParam(required = false) String name,
      @RequestParam(required = false) Double minPrice,
      @RequestParam(required = false) Double maxPrice
  ) {
    List<Product> list = productRepository.findAll();

    if (name != null && draft != null) {
      list = productRepository.findByNameContainingIgnoreCaseAndDraft(name, draft);
    } else if (name != null) {
      list = productRepository.findByNameContainingIgnoreCase(name);
    } else if (minPrice != null && maxPrice != null && draft != null) {
      list = productRepository.findByPriceBetweenAndDraft(minPrice, maxPrice, draft);
    } else if (minPrice != null && maxPrice != null) {
      list = productRepository.findByPriceBetween(minPrice, maxPrice);
    } else if (draft != null) {
      list = productRepository.findByDraft(draft);
    }

    if (category != null) {
      list.removeIf(p -> p.getCategory() == null || !category.equalsIgnoreCase(p.getCategory()));
    }

    return ResponseEntity.ok(list);
  }

  // GET single
  @GetMapping("/{id}")
  public ResponseEntity<?> getOne(@PathVariable Long id) {
    return productRepository.findById(id)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  // UPDATE
  @PutMapping("/update/{id}")
  public ResponseEntity<?> updateProduct(
      @PathVariable Long id,
      @RequestPart("payload") String payloadJson,
      @RequestParam(required = false) Boolean draft,
      @RequestParam(value = "images", required = false) MultipartFile[] images
  ) throws IOException {

    Optional<Product> optionalProduct = productRepository.findById(id);
    if (optionalProduct.isEmpty()) return ResponseEntity.notFound().build();
    Product product = optionalProduct.get();

    Map<String, Object> payload = mapper.readValue(payloadJson, Map.class);
    applyPayloadToProduct(product, payload);

    if (draft != null) product.setDraft(draft);

    if (images != null && images.length > 0) {
      product.setImageUrls(uploadImages(images));
    }

    product.setUpdatedAt(LocalDateTime.now());
    productRepository.save(product);
    return ResponseEntity.ok(product);
  }

  // DELETE
  @DeleteMapping("/delete/{id}")
  public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
    if (!productRepository.existsById(id)) {
      return ResponseEntity.notFound().build();
    }
    productRepository.deleteById(id);
    return ResponseEntity.ok("Product deleted successfully.");
  }
}
