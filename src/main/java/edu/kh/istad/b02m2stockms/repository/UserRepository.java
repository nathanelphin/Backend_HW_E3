package edu.kh.istad.b02m2stockms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.kh.istad.b02m2stockms.model.User;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, UUID>{

    @Query(
            value = """
            SELECT EXISTS(
                SELECT u.id, u.username
                FROM User AS u
                WHERE u.username = ?1
            )
            """,
            nativeQuery = false
    )
    boolean checkUsername(String username);



    boolean existsByUsername (String username );

    Optional<User> findByUsername(String username);

    Optional<User> findAllByUsernameAndIsActive(String username, Boolean isActive);
    // Expected List of user
    List<User> findByIsActive(boolean isActive);

}


