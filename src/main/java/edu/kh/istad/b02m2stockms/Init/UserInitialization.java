package edu.kh.istad.b02m2stockms.Init;


import edu.kh.istad.b02m2stockms.model.User;
import edu.kh.istad.b02m2stockms.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Component
@Slf4j
public class UserInitialization {

    private final UserRepository userRepository;

    public UserInitialization(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    void init() {
        log.info("Initializing User Data.....");
        User user1 = new User();
        User user2 = new User();
        User user3 = new User();
//        User user4 = new User();

        user1.setUsername("admin");
        user1.setName("John Doe");
        user1.setPassword("123!");
        user1.setIsActive(true);

        user2.setUsername("client");
        user2.setName("John Doey");
        user2.setPassword("Hey32!!");
        user2.setIsActive(true);

        user3.setUsername("CEO");
        user3.setName("Joe Doe");
        user3.setPassword("yy!!");
        user3.setIsActive(true);

//        user4.setUsername("VIP");
//        user4.setName("Johnny Doe");
//        user4.setPassword("Heyyyyy!!");
//        user4.setIsActive(true);
//
        if (userRepository.count() == 0) {
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);
        }
    }
}
