package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class FullStackApplication {

	public static void main(String[] args) {
		System.setProperty("org.apache.tomcat.util.httpupload.FileUploadBase.fileCountMax", "1000");
		SpringApplication.run(FullStackApplication.class, args);
	}
	 @PostConstruct
	  public void init() {
	    System.setProperty("org.apache.tomcat.util.httpupload.FileUploadBase.fileCountMax", "1000");
	  }

}
