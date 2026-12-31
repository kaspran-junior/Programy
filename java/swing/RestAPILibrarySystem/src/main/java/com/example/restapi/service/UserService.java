package com.example.restapi.service;


import com.example.restapi.repository.UserRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Setter
@Getter
@Service
public class UserService {
    private final UserRepository userRepository;
}
