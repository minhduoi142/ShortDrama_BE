package com.example.phimnganchill.controller;

import com.example.phimnganchill.dto.response.MovieResponse;
import com.example.phimnganchill.model.Movie;
import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;


public interface MovieController {
    @GetMapping("/all")
    public ResponseEntity<List<MovieResponse>> getMovies(@RequestParam(value = "pageNumber", defaultValue = "0", required = false) Integer pageNumber
            , @RequestParam(value = "pageSize", defaultValue = "20", required = false)Integer pageSize, String sortBy, String sortDir);
    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> getMovie(@PathVariable int id);
    @GetMapping("/image-movie/{movieId}")
    public ResponseEntity<byte[]> getImageMovie(@PathVariable int movieId) throws IOException;
    @GetMapping("/category-search/{category_id}")
    public ResponseEntity<List<MovieResponse>> getMoviesByCategory(@PathVariable int categoryId,
                                                           @RequestParam(value = "pageNumber", defaultValue = "0", required = false) Integer pageNumber
            ,@RequestParam(value = "pageSize", defaultValue = "20", required = false)Integer pageSize,@RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,@RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir);
}