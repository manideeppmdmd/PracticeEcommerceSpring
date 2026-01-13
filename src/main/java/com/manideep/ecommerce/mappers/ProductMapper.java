package com.manideep.ecommerce.mappers;

import com.manideep.ecommerce.dtos.FakeStoreProductsResponseDTO;
import com.manideep.ecommerce.dtos.ProductDTO;

public class ProductMapper {

  public static ProductDTO toProductDTO(
    FakeStoreProductsResponseDTO fakeStoreDTO
  ) {
    return ProductDTO.builder()
      .id(fakeStoreDTO.getId())
      .title(fakeStoreDTO.getTitle())
      .price(fakeStoreDTO.getPrice())
      .description(fakeStoreDTO.getDescription())
      .category(fakeStoreDTO.getCategory())
      .build();
  }
}
