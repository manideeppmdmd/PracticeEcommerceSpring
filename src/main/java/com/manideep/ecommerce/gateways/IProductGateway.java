package com.manideep.ecommerce.gateways;

import com.manideep.ecommerce.dtos.ProductDTO;
import java.util.List;

public interface IProductGateway {
  public List<ProductDTO> getAllProducts();
}
