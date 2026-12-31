package com.example.restapi.controller;

import com.example.restapi.model.User;
import com.example.restapi.repository.UserRepository;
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

    @PostMapping("/addUser")
    public ResponseEntity<?> addUser(@RequestBody Map<String, String> map) {

        String name = map.get("name");
        String lastname = map.get("lastname");
        String email = map.get("email");
        String nazwaKonta = map.get("acName");
        String limitString = map.get("limit");

        // Sprawdzamy puste pola
        if (name == null || name.isBlank() ||
                lastname == null || lastname.isBlank() ||
                email == null || email.isBlank() ||
                nazwaKonta == null || nazwaKonta.isBlank() ||
                limitString == null || limitString.isBlank()) {

            return new ResponseEntity<>("Wszystkie pola są wymagane",
                    HttpStatus.BAD_REQUEST);
        }

        if (userRepository.existsByAcName(nazwaKonta)) {
            return new ResponseEntity<>("Ta nazwa konta już istnieje",
                    HttpStatus.BAD_REQUEST);
        }

        int limit;

        try {
            limit = Integer.parseInt(limitString);

            if (limit < 1) {
                return new ResponseEntity<>("Limit musi być dodatni",
                        HttpStatus.BAD_REQUEST);
            }

        } catch (NumberFormatException e) {
            return new ResponseEntity<>("Podaj limit w poprawnej formie",
                    HttpStatus.BAD_REQUEST);
        }

        if (name.matches(".*[^\\p{L}\\s-].*") ||
                lastname.matches(".*[^\\p{L}\\s-].*")) {

            return new ResponseEntity<>(
                    "Imię ani nazwisko nie mogą mieć cyfr ani znaków specjalnych",
                    HttpStatus.BAD_REQUEST);
        }

        User userToSave = new User();

        userToSave.setAcName(nazwaKonta);
        userToSave.setName(name);
        userToSave.setLastname(lastname);
        userToSave.setLimit(limit);
        userToSave.setEmail(email);
        userToSave.setWypo(0);

        userRepository.save(userToSave);

        return new ResponseEntity<>("Poprawnie dodano nowego użytkownika",
                HttpStatus.CREATED);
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
