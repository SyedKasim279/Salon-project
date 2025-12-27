package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.User;

@Repository
public interface UserRepo extends JpaRepository<User,Long>
{
   
    public List<User> findAllByRole(String role);

    @Query("SELECT u FROM User u WHERE u.username=:username AND u.role=:role")
    public List<User> findAllByUserNameAndRole(String username,String role);
    
    
}
