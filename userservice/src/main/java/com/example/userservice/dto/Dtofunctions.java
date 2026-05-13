package com.example.userservice.dto;

import org.springframework.stereotype.Component;

import com.example.userservice.model.User;
@Component
public class Dtofunctions {


    public Userdto touserdto(User user){
        Userdto newuser = Userdto.builder()
                    .id(user.getId())
                    .name(user.getName())
                    .email(user.getEmail())
                    .address(user.getAddress())
                    .alerting(user.isAlerting())
                    .threshold(user.getThreshold())
                    .build();
        return newuser;
    }

    public User touser (Userdto user){
        User newuser = User.builder()
                    .name(user.getName())
                    .email(user.getEmail())
                    .address(user.getAddress())
                    .alerting(user.isAlerting())
                    .threshold(user.getThreshold())
                    .build();
        return newuser;
    }
}
