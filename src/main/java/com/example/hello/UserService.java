package com.example.hello;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Business Logic ikkada untundi
    public List<User> getAll() {
        return userRepository.findAll();
    }

    public void save(String name) {
        User user = new User(name);
        userRepository.save(user);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    public boolean update(Long id, String newName) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setName(newName);
            userRepository.save(user);
            return true;
        }
        return false;
    }
}