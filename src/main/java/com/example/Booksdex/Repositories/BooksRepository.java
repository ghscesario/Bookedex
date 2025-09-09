package com.example.Booksdex.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Booksdex.Models.Books;

public interface BooksRepository extends JpaRepository<Books, String>{
    
}
