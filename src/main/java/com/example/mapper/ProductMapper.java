package com.example.mapper;

import com.example.dto.ProductDTO;
import com.example.model.Product;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class ProductMapper {

    public Product dtoToEntity(ProductDTO dto) {
        Product p = new Product();
        if (dto.id != null) p.setId(dto.id);
        p.setName(buildName(dto));
        p.setPrice(dto.price);
        p.setCategory(dto.category);
        p.setDescription(dto.description);
        p.setTarget(dto.target);
        p.setRam(dto.ram != null ? dto.ram : Collections.emptyList());
        p.setStorage(dto.storage != null ? dto.storage : Collections.emptyList());
        p.setColor(dto.color != null ? dto.color : Collections.emptyList());
        p.setNetwork(dto.network != null ? dto.network : Collections.emptyList());
        p.setBattery(dto.battery);
        p.setDisplay(dto.display);
        p.setCamera(dto.camera);
        p.setGpu(dto.gpu);
        p.setPorts(dto.ports);
        p.setStrapSize(dto.strapSize);
        p.setWaterResistance(dto.waterResistance);
        p.setBatteryLife(dto.batteryLife);
        p.setScreenSize(dto.screenSize);
        p.setResolution(dto.resolution);
        p.setPanelType(dto.panelType);
        p.setSmartFeatures(dto.smartFeatures != null ? dto.smartFeatures : Collections.emptyList());
        p.setFeatures(dto.features != null ? dto.features : Collections.emptyList());
        p.setWireless(dto.wireless);
        p.setDraft(dto.draft);
        p.setImageUrls(dto.imageUrls != null ? dto.imageUrls : Collections.emptyList());
        p.setLink(dto.link);
        return p;
    }

    public String buildName(ProductDTO dto) {
        if (dto.name != null && !dto.name.isBlank()) return dto.name;
        StringBuilder sb = new StringBuilder();
        if (dto.name == null) { // fallback to brand+model if you pass them as part of description or extend DTO
            // adapt if needed
        }
        return sb.toString().trim();
    }
}
