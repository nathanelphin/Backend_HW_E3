package edu.kh.istad.b02m2restapi.service.impl;

import edu.kh.istad.b02m2restapi.Mapper.UserMapper;
import edu.kh.istad.b02m2restapi.dto.UserCreateRequest;
import edu.kh.istad.b02m2restapi.dto.UserResponseDTO;
import edu.kh.istad.b02m2restapi.dto.UserUpdateRequest;
import edu.kh.istad.b02m2restapi.model.User;
import edu.kh.istad.b02m2restapi.repository.UserRepository;
import edu.kh.istad.b02m2restapi.service.UserServices;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;



@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserServices {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

//    @Override
//    public UserResponseDTO updateById(UUID id, UserUpdateRequest userUpdateRequest){
//
//        User updateUser =  userRepository.findById(id)
//                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
//
//
//
//    }


    @Override
    public UserResponseDTO updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        return null;
    }

    @Override
    public UserResponseDTO create(UserCreateRequest userCreateRequest) {

        if (userRepository.existsByUsername(userCreateRequest.username())) {
        throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        User user = userMapper.mapUsertoUserResponse(userCreateRequest);
        user.setIsActive(true);
        User savedUser = userRepository.save(user);
        return userMapper.mapUsertoUserResponse(savedUser);
    }

    @Override
    public Page<UserResponseDTO> getAllWithPaging(int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return userRepository.findAll(pageable)
                .map(userMapper::mapUsertoUserResponse);

    }



    @Override
    public List<UserResponseDTO> getAll() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUsertoUserResponse)
                .toList();
    }

    @Override
    public UserResponseDTO getById(UUID id) {
         return userRepository.findById(id)
                .map(userMapper::mapUsertoUserResponse)
                .orElse(null);
    }

    @Override
    public UserResponseDTO deleteById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUsertoUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }

    @Override
    public User insert(User user) {
        return userRepository.save(user);
    }
}
