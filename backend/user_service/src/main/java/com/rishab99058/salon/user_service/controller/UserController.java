package com.rishab99058.salon.user_service.controller;

import com.rishab99058.salon.user_service.dto.UserEntityDto;
import com.rishab99058.salon.user_service.service.api.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Create User
    @PostMapping
    public ResponseEntity<UserEntityDto> addUser(@Valid @RequestBody UserEntityDto userEntityDto) {
        UserEntityDto createdUser = userService.addUser(userEntityDto);
        return ResponseEntity.ok(createdUser);
    }

    // Update User
    @PutMapping("/{id}")
    public ResponseEntity<UserEntityDto> updateUser(@PathVariable String id,@Valid @RequestBody UserEntityDto userEntityDto) {
        userEntityDto.setId(id);
        UserEntityDto updatedUser = userService.updateUser(userEntityDto);
        return ResponseEntity.ok(updatedUser);
    }

    // Delete User by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable String id) {
        String message = userService.deleteUser(id);
        return ResponseEntity.ok(message);
    }

    // Delete All Users
    @DeleteMapping
    public ResponseEntity<String> deleteAllUsers() {
        String message = userService.deleteAllUsers();
        return ResponseEntity.ok(message);
    }

    // Get User by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserEntityDto> getUserById(@PathVariable String id) {
        UserEntityDto userEntityDto = userService.getUserById(id);
        return ResponseEntity.ok(userEntityDto);
    }

    // Get All Users with Pagination using @RequestParam
    @GetMapping
    public ResponseEntity<List<UserEntityDto>> getAllUsers(
            @RequestParam(defaultValue = "1") int pageNo,
            @RequestParam(defaultValue = "10") int pageSize) {
        List<UserEntityDto> users = userService.getAllUsers(pageNo, pageSize);
        return ResponseEntity.ok(users);
    }
}
