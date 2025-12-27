package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserService userservice;
    
    @PostMapping()
    public ResponseEntity<User> create( @RequestBody User user) {
        User saved = userservice.create(user);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    
    
    @GetMapping("/role/{role}")
    public ResponseEntity<?> getByRole(@PathVariable String role)
    {
        List<User> ch=userservice.getByRole(role);
        if(ch.isEmpty())
        {
            return new ResponseEntity<>("No users found with role: "+role,HttpStatus.NO_CONTENT);
        }   
        else
        {
            return new ResponseEntity<>(ch,HttpStatus.OK);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable Long id) {
        User user = userservice.getById(id);
        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(user, HttpStatus.OK);
    }
    @GetMapping()
    public ResponseEntity<List<User>> getAll()
    {
        List<User> ch=userservice.getAll();
        return new ResponseEntity<>(ch,HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<User> update(
            @PathVariable Long id,
            @Valid @RequestBody User user) {

        User updated = userservice.update(id, user);
        if (updated == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
    }
    @GetMapping("/username/{username}/role/{role}")
    public ResponseEntity<List<User>> getByUserNameAndRole(@PathVariable String username,@PathVariable String role)
    {
        List<User> ch=userservice.getByUserNameAndRole(username,role);
        if(!ch.isEmpty())
        {
            return new ResponseEntity<>(ch,HttpStatus.OK);
        }
        else{
                return null;
        }
    }
    
}
