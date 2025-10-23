package com.rishab99058.salon.user_service.service.impl;

import com.rishab99058.salon.user_service.dto.UserEntityDto;
import com.rishab99058.salon.user_service.entity.UserEntity;
import com.rishab99058.salon.user_service.exception.AppCommonException;
import com.rishab99058.salon.user_service.repository.UserEntityRepository;
import com.rishab99058.salon.user_service.service.api.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserEntityRepository userEntityRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserEntityDto addUser(UserEntityDto userEntityDto) {
        try {
            UserEntity entity = modelMapper.map(userEntityDto, UserEntity.class);
            entity.setCreatedAt(LocalDateTime.now());
            entity.setUpdatedAt(LocalDateTime.now());
            UserEntity userEntity = userEntityRepository.save(entity);
            return modelMapper.map(userEntity, UserEntityDto.class);
        } catch (Exception e) {
            log.error("Exception while adding user", e);
            throw new AppCommonException("Failed to add user: " + e.getLocalizedMessage());
        }
    }

    @Override
    public UserEntityDto updateUser(UserEntityDto userEntityDto) {
        try {
            Optional<UserEntity> optionalEntity = userEntityRepository.findById(userEntityDto.getId());
            if (optionalEntity.isEmpty()) {
                throw new AppCommonException("User not found");
            }
            UserEntity entity = optionalEntity.get();
            modelMapper.map(userEntityDto, entity);
            entity.setUpdatedAt(LocalDateTime.now());
            UserEntity updatedEntity = userEntityRepository.save(entity);
            return modelMapper.map(updatedEntity, UserEntityDto.class);
        } catch (Exception e) {
            log.error("Exception while updating user", e);
            throw new AppCommonException("Failed to update user: " + e.getMessage());
        }
    }

    @Override
    public String deleteUser(String id) {
        try {
            Optional<UserEntity> optionalEntity = userEntityRepository.findById(id);
            if (optionalEntity.isEmpty()) {
                throw new AppCommonException("User not found");
            }
            userEntityRepository.delete(optionalEntity.get());
            return "User has been deleted successfully";
        } catch (Exception e) {
            log.error("Exception while deleting user", e);
            throw new AppCommonException("Failed to delete user: " + e.getMessage());
        }
    }

    @Override
    public String deleteAllUsers() {
        try {
            userEntityRepository.deleteAll();
            return "All users have been deleted successfully";
        } catch (Exception e) {
            log.error("Exception while deleting all users", e);
            throw new AppCommonException("Failed to delete all users: " + e.getMessage());
        }
    }

    @Override
    public List<UserEntityDto> getAllUsers(int pageNo, int pageSize) {
        try {
            Pageable pageable = PageRequest.of(pageNo-1, pageSize, Sort.by("fullName").ascending());
            Page<UserEntity> pageResult = userEntityRepository.findAll(pageable);
            return pageResult.getContent()
                    .stream()
                    .map(userEntity -> modelMapper.map(userEntity, UserEntityDto.class))
                    .toList();
        } catch (Exception e) {
            log.error("Exception while fetching all users", e);
            throw new AppCommonException("Failed to fetch users: " + e.getMessage());
        }
    }

    @Override
    public UserEntityDto getUserById(String id) {
        try {
            Optional<UserEntity> optionalEntity = userEntityRepository.findById(id);
            if (optionalEntity.isEmpty()) {
                throw new AppCommonException("User not found");
            }
            return modelMapper.map(optionalEntity.get(), UserEntityDto.class);
        } catch (Exception e) {
            log.error("Exception while fetching user by ID", e);
            throw new AppCommonException("Failed to fetch user: " + e.getMessage());
        }
    }
}
