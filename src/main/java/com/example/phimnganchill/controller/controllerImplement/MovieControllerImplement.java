package com.example.phimnganchill.controller.controllerImplement;

import com.example.phimnganchill.controller.MovieController;
import com.example.phimnganchill.dto.response.MovieResponse;
import com.example.phimnganchill.model.Movie;
import com.example.phimnganchill.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
@RestController
@RequestMapping("/movies")
public class MovieControllerImplement implements MovieController {
    @Autowired
    MovieService movieService;

    @Override
    public ResponseEntity<List<MovieResponse>> getMovies(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        return new ResponseEntity<>(movieService.getMovies(pageNumber, pageSize, sortBy, sortDir), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MovieResponse> getMovie(int id) {
        return new ResponseEntity<>(movieService.getMovie(id), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<byte[]> getImageMovie(int movieId) throws IOException {
        return new ResponseEntity<>(movieService.getImageMovie(movieId), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<MovieResponse>> getMoviesByCategory(int category_id, Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        return new ResponseEntity<>(movieService.getMoviesByCategory(category_id, pageNumber, pageSize, sortBy, sortDir), HttpStatus.OK);
    }
}
