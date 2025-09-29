package com.example.phimnganchill.controller;

import com.example.phimnganchill.model.Category;
import com.example.phimnganchill.model.Movie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public interface CategoryController {
    @GetMapping("/all")
    public ResponseEntity<List<Category>> getCategories();


}
