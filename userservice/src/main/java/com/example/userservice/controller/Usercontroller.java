package com.example.userservice.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.userservice.dto.Userdto;
import com.example.userservice.service.UserService;

@RestController
@RequestMapping("/api/users")
public class Usercontroller {
    @Autowired
    private UserService service;



    @PostMapping
    public ResponseEntity<Userdto> createUserController(
            @RequestBody Userdto user) {
        Optional<Userdto> optionalUser =service.CreateUser(user);
        if (optionalUser.isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(optionalUser.get());
        }
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Userdto> getUser(@PathVariable long id){
        Optional<Userdto> optionalUser =service.GetUser(id);
        if(optionalUser.isPresent()){
            return ResponseEntity
            .status(HttpStatus.OK)
            .body(optionalUser.get());
        }

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Userdto>updateUser(@PathVariable long id,@RequestBody Userdto user){
        Optional<Userdto> updated = service.UpdateUser(id, user);
        if (updated.isPresent()){
            return ResponseEntity
                .status(HttpStatus.OK)
                .body(updated.get());
        }
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        boolean deleted = service.deleteUser(id);
        if (deleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("User deleted successfully");
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("User not found");
    }
    


 
}
