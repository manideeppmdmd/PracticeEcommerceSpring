package com.manideep.ecommerce.services;

import com.manideep.ecommerce.dtos.ProductDTO;
import java.util.List;

public interface IProductService {
  List<ProductDTO> getAllProducts();
}
