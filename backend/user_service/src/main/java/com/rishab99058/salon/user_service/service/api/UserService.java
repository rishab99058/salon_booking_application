package com.rishab99058.salon.user_service.service.api;

import com.rishab99058.salon.user_service.dto.UserEntityDto;

import java.util.List;

public interface UserService {

    UserEntityDto addUser(UserEntityDto userEntityDto);
    UserEntityDto updateUser(UserEntityDto userEntityDto);
    String deleteUser(String id);
    String deleteAllUsers();
    List<UserEntityDto> getAllUsers(int pageNo, int pageSize);
    UserEntityDto getUserById(String id);

}
