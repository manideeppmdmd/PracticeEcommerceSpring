package com.manideep.ecommerce.gateways;

import com.manideep.ecommerce.dtos.FakeStoreUserResponseDTO;
import com.manideep.ecommerce.dtos.UserDTO;
import com.manideep.ecommerce.gateways.api.FakeStoreUserAPI;
import com.manideep.ecommerce.mappers.UserMapper;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class FakeUserGateway implements IUserGateway {

  private final FakeStoreUserAPI fakeStoreUserAPI;

  public FakeUserGateway(FakeStoreUserAPI _fakeStoreUserAPI) {
    this.fakeStoreUserAPI = _fakeStoreUserAPI;
  }

  @Override
  public List<UserDTO> getAllUsers() throws IOException {
    List<FakeStoreUserResponseDTO> response =
      this.fakeStoreUserAPI.getAllFakeUsers().execute().body();

    if (response == null) {
      return null;
    }

    List<UserDTO> users = response
      .stream()
      .map(UserMapper::toUserDTO)
      .collect(Collectors.toList());

    return users;
  }
}
