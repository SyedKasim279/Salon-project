package com.examly.springapp.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController 
{
    @Autowired
    ProductService ps;

   
    @PostMapping
     public ResponseEntity<Product> create(@Valid @RequestBody Product product) {
         Product saved = ps.create(product);
         return new ResponseEntity<>(saved, HttpStatus.CREATED);
     }

  
     @GetMapping()
     public ResponseEntity<List<Product>> getAll() {
         List<Product> list = ps.getAll();
         if (list.isEmpty()) {
             return new ResponseEntity<>(HttpStatus.NO_CONTENT);
         }
         return new ResponseEntity<>(list, HttpStatus.OK);
     }

    
    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        Product product = ps.getById(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

     @PutMapping("/{id}")
     public ResponseEntity<Product> update(
             @PathVariable Long id,
             @Valid @RequestBody Product product) {

         Product updated = ps.update(id, product);
         if (updated == null) {
             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }
         return new ResponseEntity<>(updated, HttpStatus.OK);
     }
    
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getBycategoryName(@PathVariable String categoryName)
    {
        List<Product> ch=ps.getBycategoryName(categoryName);
        return new ResponseEntity<>(ch,HttpStatus.OK);
        
    }
    @GetMapping("/name/{productName}")
    public ResponseEntity<?> getByName(@PathVariable String productName)
    {
        List<Product> ch=ps.getByName(productName);
        if(ch.isEmpty())
        {
            return new ResponseEntity<>("No products found with name: "+productName,HttpStatus.NOT_FOUND);
        }
        else{
            return new ResponseEntity<>(ch,HttpStatus.OK);
        }
    }

    
    
}
