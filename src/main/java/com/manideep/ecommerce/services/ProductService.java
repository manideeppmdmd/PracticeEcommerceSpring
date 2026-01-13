package com.manideep.ecommerce.services;

import com.manideep.ecommerce.dtos.ProductDTO;
import com.manideep.ecommerce.gateways.IProductGateway;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService implements IProductService {

  private final IProductGateway productGateway;

  public ProductService(IProductGateway _productGateway) {
    this.productGateway = _productGateway;
  }

  @Override
  public List<ProductDTO> getAllProducts() {
    return this.productGateway.getAllProducts();
  }
}
