package com.example.Online_Bookstore.repository;
 
import com.example.Online_Bookstore.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
 
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}