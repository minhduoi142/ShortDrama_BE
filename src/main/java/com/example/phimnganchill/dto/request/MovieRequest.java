package com.example.phimnganchill.dto.request;

import com.example.phimnganchill.model.Category;
import lombok.Data;

import java.util.List;

@Data
public class MovieRequest {
        String title;
        String description;
        List<CategoryRequest> categories;
}
