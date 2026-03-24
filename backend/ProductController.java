package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @GetMapping("/products")
    public List<Product> getAll() {
        return repo.findAll();
    }

    @PostMapping("/products")
    public Product add(@RequestBody Product p) {
        return repo.save(p);
    }
}