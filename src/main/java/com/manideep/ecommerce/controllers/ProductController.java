package com.manideep.ecommerce.controllers;

import com.manideep.ecommerce.dtos.ProductDTO;
import com.manideep.ecommerce.services.IProductService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

  private final IProductService productService;

  public ProductController(IProductService _productService) {
    this.productService = _productService;
  }

  @GetMapping
  public ResponseEntity<List<ProductDTO>> getAllProducts() {
    return ResponseEntity.ok(this.productService.getAllProducts());
  }
}
