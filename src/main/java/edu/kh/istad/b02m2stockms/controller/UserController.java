package edu.kh.istad.b02m2stockms.controller;

import edu.kh.istad.b02m2stockms.dto.UserCreateRequest;
import edu.kh.istad.b02m2stockms.dto.UserResponseDTO;
import edu.kh.istad.b02m2stockms.service.UserServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor

public class UserController {

    private final UserServices userService;


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserResponseDTO create(@Valid @RequestBody UserCreateRequest userCreateRequest) {
        return userService.create(userCreateRequest);
    }


    @GetMapping("/paging")
    public Page<UserResponseDTO> getAllWithPaging(
            @RequestParam(required = false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "25") int pageSize
    ) {
        return userService.getAllWithPaging(pageNumber, pageSize);
    }

    @GetMapping
    public List<UserResponseDTO> getAll() {
        return userService.getAll();
    }

//    @GetMapping("/paging")
//    public Page<UserResponseDTO> getAllWithPaging(
//            @RequestParam int pageNumber,
//            @RequestParam int pageSize
//    ) {
//        return userService.getAllWithPaging(pageNumber, pageSize);
//    }
//    @GetMapping
//    public List<UserResponseDTO> getAll() {
//        return userService.getAll();
//    }
//
//
    @GetMapping("/{id}")
    public UserResponseDTO getById(@PathVariable UUID id) {

        return userService.getById(id);
    }



    @DeleteMapping("/{id}")
    public UserResponseDTO deleteById(@PathVariable UUID id) {
        return userService.deleteById(id);
    }

//    @PostMapping
//    public User insert(@RequestBody User user) {
//
//        return userService.insert(user);
    //    }
//    @ResponseStatus(HttpStatus.CREATED)
//    @PostMapping
//        public UserResponseDTO insert(@Valid @RequestBody UserCreateRequest userCreateRequest) {
//            return userService.create(userCreateRequest);
//        }

}
