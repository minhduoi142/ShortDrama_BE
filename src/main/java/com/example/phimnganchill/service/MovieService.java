package com.example.phimnganchill.service;

import com.example.phimnganchill.dto.request.MovieRequest;
import com.example.phimnganchill.dto.response.MovieResponse;
import com.example.phimnganchill.model.Movie;
import com.example.phimnganchill.repository.MovieRepository;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public interface MovieService {
    public List<MovieResponse> getMovies(Integer pageNumber,
                                         Integer pageSize,
                                         String sortBy,
                                         String sortDir);
    public MovieResponse getMovie(int id);
    public byte[] getImageMovie(int movieId) throws IOException;
    public List<MovieResponse> getMoviesByCategory(int categoryId,int pageNumber, int pageSize, String sortBy, String sortDir );
    public MovieRequest creatMovie(MovieRequest movieRequest);
    public List<MovieRequest> createMovies(List<MovieRequest> movieRequests);
    public Movie updateMovie(Movie movie);
    public String deleteMovie(int id);
}
