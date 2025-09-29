package com.example.phimnganchill.service;

import com.example.phimnganchill.model.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategeryService {
    public List<Category> getCategories();

}
