package edu.kh.istad.b02m2restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.kh.istad.b02m2restapi.model.User;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, UUID>{

    @Query(
            value = """
    SELECT EXISTS(
        SELECT u
        FROM User as u
        WHERE u.username = ?1    
        )
    """,
            nativeQuery = false
    )


    boolean checkUsername(String username);



    boolean existsByUsername (String username );
    // what type of output do you think why we use Optional<user> ?
    // Why optional Specifically
    Optional<User> findByUserName(String username);

    Optional<User> findAllByUsernameAndisActive(String username, Boolean isActive);
    // Expected List of user
    List<User> findByIsActive(boolean isActive);

}


