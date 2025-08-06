package com.riteshLearning.crudapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.riteshLearning.crudapi.Model.User;

public interface  UserRepository extends JpaRepository<User, Long> {
    
}
