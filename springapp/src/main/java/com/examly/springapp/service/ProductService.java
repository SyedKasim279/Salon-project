package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductService {
    @Autowired
    ProductRepo pr;
    public List<Product> getAll()
    {
        return pr.findAll();
    }
    public Product getById(Long id) {
        return pr.findById(id).orElse(null);
    }
    public Product create(Product product)
    {
        return pr.save(product);
    }
    public Product update(Long id,Product product)
    {
        Optional<Product> ch=pr.findById(id);
        if(ch.isPresent())
        {
            product.setProductId(id);
            return pr.save(product);
        }
        else 
        {
            return null;
        }
    }
    public List<Product> getBycategoryName(String categoryName)
    {
        return pr.findAllBycategoryName(categoryName);
    }
    public List<Product> getByName(String productName)
    {
        return pr.findByProductName(productName);
    }
    
}
