package com.manideep.ecommerce.gateways;

import com.manideep.ecommerce.dtos.FakeStoreProductsResponseDTO;
import com.manideep.ecommerce.dtos.FakeStoreUserResponseDTO;
import com.manideep.ecommerce.dtos.ProductDTO;
import com.manideep.ecommerce.dtos.UserDTO;
import com.manideep.ecommerce.mappers.ProductMapper;
import com.manideep.ecommerce.mappers.UserMapper;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class FakeProductsGateway implements IProductGateway {

  private final RestClient restClient;

  public FakeProductsGateway(RestClient _restClient) {
    this.restClient = _restClient;
  }

  @Override
  public List<ProductDTO> getAllProducts() {
    List<FakeStoreProductsResponseDTO> response =
      // this.fakeStoreUserAPI.getAllFakeUsers().execute().body();
      restClient
        .get()
        .uri("/products")
        .retrieve()
        .body(
          new ParameterizedTypeReference<
            List<FakeStoreProductsResponseDTO>
          >() {}
        );

    if (response == null) {
      return null;
    }

    List<ProductDTO> products = response
      .stream()
      .map(ProductMapper::toProductDTO)
      .collect(Collectors.toList());

    return products;
  }
}
