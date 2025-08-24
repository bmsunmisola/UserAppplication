package com.example.UserApplication.Controller;

import com.example.UserApplication.Model.User;
import com.example.UserApplication.Repository.UserRepository;
import com.example.UserApplication.Services.RestApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("home")
public class UserController {
    @Autowired
    UserRepository userRepository;
    @Autowired
    RestApiService restApiService;


    @GetMapping("/users")
    public List<User> getAllItems() {
        return userRepository.findAll();
    }

    @PostMapping("/createuser")
    public User createItem(@RequestBody User user) {
        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));
        return userRepository.save(user);
    }

    @PutMapping("/items/{id}")
    public User updateItem(@PathVariable Integer id, @RequestBody User user) {
        User oldProduct = userRepository.findById(id).orElseThrow();
        oldProduct.setUsername(user.getUsername());
        return userRepository.save(oldProduct);
    }

    @DeleteMapping("/items/{id}")
    public void deleteItem(@PathVariable Integer id) {
        userRepository.deleteById(id);
    }

    //api calls to the second service
    record Product(String description, String productName,
                   Integer price, Integer amount){ }

    @GetMapping("/webFluxUsers")
    public List<User> getAllItemsClient() {
        return userRepository.findAll();
    }



}
