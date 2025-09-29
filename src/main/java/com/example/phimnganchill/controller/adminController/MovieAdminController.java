package com.example.phimnganchill.controller.adminController;

import com.example.phimnganchill.dto.request.MovieRequest;
import com.example.phimnganchill.model.Movie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


public interface MovieAdminController {
    @PostMapping("")
    public ResponseEntity<MovieRequest> creatMovie(@RequestBody MovieRequest movieRequest);
    @PostMapping("/list-movie")
    public ResponseEntity<List<MovieRequest>> createMovies(@RequestBody List<MovieRequest> movies);
    @PutMapping("")
    public ResponseEntity<Movie> updateMovie(@RequestBody Movie movie);
    @DeleteMapping("")
    public ResponseEntity<?> deleteMovie(@RequestParam int id);
}
