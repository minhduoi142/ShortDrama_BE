package com.example.phimnganchill.controller.controllerImplement;

import com.example.phimnganchill.controller.adminController.MovieAdminController;
import com.example.phimnganchill.dto.request.MovieRequest;
import com.example.phimnganchill.model.Movie;
import com.example.phimnganchill.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/movies")
public class MovieAdminControllerImplement implements MovieAdminController {
    @Autowired
    MovieService movieService;
    @Override
    public ResponseEntity<MovieRequest> creatMovie(MovieRequest movieRequest) {
        return new ResponseEntity<>(movieService.creatMovie(movieRequest), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<MovieRequest>> createMovies(List<MovieRequest> movies) {
        return new ResponseEntity<>(movieService.createMovies(movies), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Movie> updateMovie(Movie movie) {
        return new ResponseEntity<>(movieService.updateMovie(movie), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> deleteMovie(int id) {
        return new ResponseEntity<>(movieService.deleteMovie(id), HttpStatus.OK);
    }

}
