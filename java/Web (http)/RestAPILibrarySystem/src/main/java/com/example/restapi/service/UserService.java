package com.example.restapi.service;


import com.example.restapi.exeption.IllegalObjectArgumentException;
import com.example.restapi.exeption.LengthRequiredException;
import com.example.restapi.model.User;
import com.example.restapi.repository.BookRepository;
import com.example.restapi.repository.UserRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@RequiredArgsConstructor
@Setter
@Getter
@Service
public class UserService {
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public String addUser(Map<String,String> map){
        String name = map.get("name");
        String lastname = map.get("lastname");
        String email = map.get("email");
        String nazwaKonta = map.get("acName");
        String limitString = map.get("limit");

        if (name == null || name.isBlank() ||
                lastname == null || lastname.isBlank() ||
                email == null || email.isBlank() ||
                nazwaKonta == null || nazwaKonta.isBlank() ||
                limitString == null || limitString.isBlank()) {

            throw new LengthRequiredException("Wszystkie pola są wymagane");
        }

        if (userRepository.existsByAcName(nazwaKonta)) {
            throw new IllegalObjectArgumentException("Ta nazwa konta już istnieje");
        }

        int limit;

        try {
            limit = Integer.parseInt(limitString);

            if (limit < 1) {
                throw new IllegalObjectArgumentException("Limit musi być dodatni");
            }

        } catch (NumberFormatException e) {
            throw new IllegalObjectArgumentException("Podaj limit w poprawnej formie");
        }

        if (name.matches(".*[^\\p{L}\\s-].*") ||
                lastname.matches(".*[^\\p{L}\\s-].*")) {

            throw new IllegalObjectArgumentException(
                    "Imię ani nazwisko nie mogą mieć cyfr ani znaków specjalnych");
        }

        User userToSave = new User();

        userToSave.setAcName(nazwaKonta);
        userToSave.setName(name);
        userToSave.setLastname(lastname);
        userToSave.setLimit(limit);
        userToSave.setEmail(email);
        userToSave.setWypo(0);

        userRepository.save(userToSave);

        return "Poprawnie dodano nowego użytkownika";
    }
}
