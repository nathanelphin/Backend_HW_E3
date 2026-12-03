package edu.kh.istad.b02m2restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.kh.istad.b02m2restapi.model.User;

import java.util.List;
import java.util.UUID;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, UUID>{

//    Optional<User> findAllByUsernameAndisActive(String username, Boolean isActive);
}


