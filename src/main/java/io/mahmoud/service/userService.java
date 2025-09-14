package io.mahmoud.service;

import io.mahmoud.repository.userRepository;
import io.mahmoud.model.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class userService {

    private final userRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User findByUsername(String username){
        return userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("User not found") );
    }


    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public Long countUsers(){
        return userRepository.count();
    }

    public User createUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
}
