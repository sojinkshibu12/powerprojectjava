package com.example.userservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.userservice.model.User;

public interface UserRepository extends JpaRepository<User,Long>{

}
