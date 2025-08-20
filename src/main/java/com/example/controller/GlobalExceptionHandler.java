package com.example.controller;

import org.apache.tomcat.util.http.fileupload.impl.FileCountLimitExceededException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(FileCountLimitExceededException.class)
  public ResponseEntity<?> handleTooManyParts(FileCountLimitExceededException ex) {
    String msg = "Form mein bahut zyada parts hain (multi-select ya images). " +
        "Koshish karo ke saare specs ek JSON payload mein bhejo aur images ki sankhya kam karo.";
    return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE).body(msg);
  }
}
