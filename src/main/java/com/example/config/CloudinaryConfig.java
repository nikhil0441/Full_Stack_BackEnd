package com.example.config;



import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

  @Bean
  public Cloudinary cloudinary() {
    return new Cloudinary(ObjectUtils.asMap(
    		 "cloud_name", "djmorlu4t",
             "api_key", "536792543451126",
             "api_secret", "0kdiQYXv-RFrMvQW2JalcP33byU"
    ));
  }
}
