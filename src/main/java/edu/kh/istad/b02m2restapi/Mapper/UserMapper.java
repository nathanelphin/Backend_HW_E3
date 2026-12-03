package edu.kh.istad.b02m2restapi.Mapper;

import edu.kh.istad.b02m2restapi.dto.UserCreateRequest;
import edu.kh.istad.b02m2restapi.dto.UserResponseDTO;
import edu.kh.istad.b02m2restapi.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponseDTO mapUsertoUserResponse(User user);

    User mapUsertoUserResponse(UserCreateRequest request);
}
