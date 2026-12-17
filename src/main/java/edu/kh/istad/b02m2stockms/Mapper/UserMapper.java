package edu.kh.istad.b02m2stockms.Mapper;

import edu.kh.istad.b02m2stockms.dto.UserCreateRequest;
import edu.kh.istad.b02m2stockms.dto.UserResponseDTO;
import edu.kh.istad.b02m2stockms.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponseDTO mapUsertoUserResponse(User user);

    User mapUsertoUserResponse(UserCreateRequest request);
}
