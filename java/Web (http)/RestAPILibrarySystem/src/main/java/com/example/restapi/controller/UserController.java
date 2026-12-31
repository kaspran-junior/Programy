package com.example.restapi.controller;

import com.example.restapi.model.User;
import com.example.restapi.repository.UserRepository;
import com.example.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final UserService userService;

    @PostMapping("/addUser")
    public ResponseEntity<?> addUser(@RequestBody Map<String, String> map) {
        return new ResponseEntity<>(userService.addUser(map),HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAllUsers() {

        List<User> users = userRepository.findAll();

        if (users.isEmpty()) {
            return new ResponseEntity<>("Nie ma żadnych użytkowników",
                    HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(users, HttpStatus.OK);
        }
    }

    @DeleteMapping("/deleteUser/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable String userId) {

        Optional<User> user = userRepository.findById(userId);

        if (user.isPresent()) {
            userRepository.deleteById(userId);

            return new ResponseEntity<>("Poprawnie usunięto użytkownika",
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Nie znaleziono użytkownika",
                    HttpStatus.NOT_FOUND);
        }
    }
}
