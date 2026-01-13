package com.manideep.ecommerce.gateways;

import com.manideep.ecommerce.dtos.UserDTO;
import java.io.IOException;
import java.util.List;

public interface IUserGateway {
  List<UserDTO> getAllUsers() throws IOException;
}
