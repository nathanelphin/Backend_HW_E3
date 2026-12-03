package edu.kh.istad.b02m2restapi.service;


import edu.kh.istad.b02m2restapi.dto.UserCreateRequest;
import edu.kh.istad.b02m2restapi.dto.UserResponseDTO;
import edu.kh.istad.b02m2restapi.model.User;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserServices {

    UserResponseDTO create(UserCreateRequest);

    Page<UserResponseDTO> getAllWithPaging(int pageNumber, int pageSize);

    List<UserResponseDTO> getAll();

    UserResponseDTO getById(UUID id);

    UserResponseDTO deleteById(UUID id);

    User insert(User user);
}
