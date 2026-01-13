package com.manideep.ecommerce.controllers;

import com.manideep.ecommerce.dtos.UserDTO;
import com.manideep.ecommerce.services.IUserService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

  private final IUserService userService;

  public UserController(IUserService _userService) {
    this.userService = _userService;
  }

  @GetMapping
  public ResponseEntity<List<UserDTO>> getAllUsers() throws Exception {
    return ResponseEntity.ok(this.userService.getAllUsers());
  }
}
