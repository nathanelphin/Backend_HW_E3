package edu.kh.istad.b02m2restapi.Init;


import edu.kh.istad.b02m2restapi.model.User;
import edu.kh.istad.b02m2restapi.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
@Slf4j
public class    UserInitialization {

    private final UserRepository userRepository;

    public UserInitialization(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    void init() {
        log.info("Initializing User Data.....");
//        User user1 = new User();
//        User user2 = new User();
//        User user3 = new User();
//        User user4 = new User();

//        user1.setUsername("admin");
//        user1.setName("John Doe");
//        user1.setPassword("123!");
//        user1.setIsActive(true);
//
//        user2.setUsername("client");
//        user2.setName("John Doey");
//        user2.setPassword("Hey32!!");
//        user2.setIsActive(true);
//
//        user3.setUsername("CEO");
//        user3.setName("Joe Doe");
//        user3.setPassword("yy!!");
//        user3.setIsActive(true);
//
//        user4.setUsername("VIP");
//        user4.setName("Johnny Doe");
//        user4.setPassword("Heyyyyy!!");
//        user4.setIsActive(true);
//
//        if (userRepository.count() == 0) {
//            userRepository.saveAll(List.of(
//                    User.builder().name("John Doe").username("johndoe").password("password123").isActive(true).build(),
//                    User.builder().name("Jane Smith").username("janesmith").password("secret456").isActive(true).build(),
//                    User.builder().name("Alex Johnson").username("alex").password("pass789").isActive(false).build()
    }
}
