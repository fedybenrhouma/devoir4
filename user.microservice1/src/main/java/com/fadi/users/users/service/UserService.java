package com.fadi.users.users.service;


import com.fadi.users.users.entity.Role;
import com.fadi.users.users.entity.User;
import com.fadi.users.users.register.RegistationRequest;

import java.util.List;

public interface UserService {
  User saveUser(User user);
  User findUserByUsername (String username);
  Role addRole(Role role);
  User addRoleToUser(String username, String rolename);
  List<User> findAllUsers();
  User registerUser(RegistationRequest request);
  User validateToken(String code);

}
