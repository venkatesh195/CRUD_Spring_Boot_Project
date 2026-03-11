package com.example.hello;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    // Ippudu Repository badulu Service ni vaduthunnam
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/add")
    public String addUser(@RequestParam String name) {
        userService.save(name);
        return "User " + name + " saved!";
    }

    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.getAll();
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return "User deleted!";
    }

    @GetMapping("/update/{id}")
    public String updateUser(@PathVariable Long id, @RequestParam String name) {
        boolean isUpdated = userService.update(id, name);
        return isUpdated ? "Updated!" : "User Not Found!";
    }
}