package com.manideep.ecommerce.services;

import com.manideep.ecommerce.dtos.UserDTO;
import java.util.List;

public interface IUserService {
  List<UserDTO> getAllUsers() throws Exception;
}
