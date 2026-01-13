package com.manideep.ecommerce.services;

import com.manideep.ecommerce.dtos.UserDTO;
import com.manideep.ecommerce.gateways.IUserGateway;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService implements IUserService {

  private final IUserGateway userGateway;

  public UserService(IUserGateway _userGateway) {
    this.userGateway = _userGateway;
  }

  @Override
  public List<UserDTO> getAllUsers() throws Exception {
    return userGateway.getAllUsers();
  }
}
