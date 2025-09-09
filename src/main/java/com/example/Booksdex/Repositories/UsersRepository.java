package com.example.Booksdex.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Booksdex.Models.Users;

public interface UsersRepository extends JpaRepository<Users, String>{
    
}
