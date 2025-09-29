package com.example.phimnganchill.controller.controllerImplement;

import com.example.phimnganchill.controller.CategoryController;
import com.example.phimnganchill.model.Category;
import com.example.phimnganchill.model.Movie;
import com.example.phimnganchill.service.CategeryService;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class CategoryControllerImplement implements CategoryController {

    @Override
    public ResponseEntity<List<Category>> getCategories() {
        return null;
    }
}
