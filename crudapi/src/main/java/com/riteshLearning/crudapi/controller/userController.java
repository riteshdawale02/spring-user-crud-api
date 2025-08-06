package com.riteshLearning.crudapi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.riteshLearning.crudapi.Model.User;
import com.riteshLearning.crudapi.repository.UserRepository;


@RestController
@RequestMapping("/user")
public class userController {
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public User createUser(@RequestBody User user){
        return userRepository.save(user);
    }

    @GetMapping
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id){
        return userRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public String updteUserEmail(@PathVariable Long id,@RequestBody User newUserData){
        Optional<User> user = userRepository.findById(id);
        
        if(user.isPresent()){
            User existingUser = user.get();
            existingUser.setEmail(newUserData.getEmail());
            userRepository.save(existingUser);
            return "Email Updated Successfully";
        }else{
            return "User Not Found";
        }
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id){
        userRepository.deleteById(id);
        return "Deleted Successfully";
    }
}
