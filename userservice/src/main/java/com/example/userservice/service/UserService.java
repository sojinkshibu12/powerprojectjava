package com.example.userservice.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.userservice.dto.Dtofunctions;
import com.example.userservice.dto.Userdto;
import com.example.userservice.model.User;
import com.example.userservice.repo.UserRepository;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
public class UserService {
    @Autowired
    private UserRepository repository;

    @Autowired
    private Dtofunctions dtoutil;


    public Optional<Userdto> CreateUser(Userdto user){
        User newuser =  repository.save(dtoutil.touser(user));
        Userdto returnuser = dtoutil.touserdto(newuser);
        return Optional.of(returnuser);
    }

    public Optional<Userdto> GetUser(long id){
        Optional<User> newuser = repository.findById(id);
        if(newuser.isPresent()){
            Userdto user = dtoutil.touserdto(newuser.get());
            
            return Optional.of(user);
        }
        return Optional.empty();
    }

    public Optional<Userdto> UpdateUser(long id,Userdto user){
        Optional<User> olduser = repository.findById(id);

        if(olduser.isPresent()){
            User updated = olduser.get();
            updated.setName(user.getName());
            updated.setAddress(user.getAddress());
            updated.setEmail(user.getEmail());
            updated.setAlerting(user.isAlerting());
            updated.setThreshold(user.getThreshold());;
            Userdto returnval = dtoutil.touserdto(repository.save(updated));
            return Optional.of(returnval);

        }
        return Optional.empty();
    }

    public boolean deleteUser(Long id) {
        Optional<User> optionalUser = repository.findById(id);
        if (optionalUser.isPresent()) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
