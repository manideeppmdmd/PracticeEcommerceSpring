package com.manideep.ecommerce.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FakeStoreProductsResponseDTO {

  public int id;
  public String title;
  public double price;
  public String description;
  public String category;
  public String image;
}
