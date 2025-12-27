package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserService {
    @Autowired
    UserRepo userrepo;
    public User create(User user)
    {
        return userrepo.save(user);
    }
    public User getById(Long id) {
        return userrepo.findById(id).orElse(null);
    }
    public List<User> getByRole(String role)
    {
        return userrepo.findAllByRole(role);
    }
    public List<User> getAll()
    {
        return userrepo.findAll();
    }
    public User update(Long id, User user) {
        if (!userrepo.existsById(id)) return null;
        user.setId(id);
        return userrepo.save(user);
    }
    public List<User> getByUserNameAndRole(String username,String role)
    {
        return userrepo.findAllByUserNameAndRole(username,role);
    }
    


}
