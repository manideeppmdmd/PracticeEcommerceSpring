package com.manideep.ecommerce.gateways.api;

import com.manideep.ecommerce.dtos.FakeStoreUserResponseDTO;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface FakeStoreUserAPI {
  @GET("/users")
  Call<List<FakeStoreUserResponseDTO>> getAllFakeUsers();
}
