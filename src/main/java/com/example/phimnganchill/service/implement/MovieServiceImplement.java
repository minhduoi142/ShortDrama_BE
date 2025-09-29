package com.example.phimnganchill.service.implement;

import com.example.phimnganchill.config.Exception.ResourceNotFoundException;
import com.example.phimnganchill.dto.request.MovieRequest;
import com.example.phimnganchill.dto.response.EpisodeResponse;
import com.example.phimnganchill.dto.response.MovieResponse;
import com.example.phimnganchill.model.Category;
import com.example.phimnganchill.model.Episode;
import com.example.phimnganchill.model.Movie;
import com.example.phimnganchill.repository.CategoryRepository;
import com.example.phimnganchill.repository.MovieRepository;
import com.example.phimnganchill.service.MovieService;
import com.example.phimnganchill.service.helper.RootLink;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieServiceImplement implements MovieService {
    @Autowired
    RootLink rootLink;
    @Autowired
    MovieRepository movieRepository;
    @Autowired
    CategoryRepository categoryRepository;
    @Override
    public List<MovieResponse> getMovies(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        Sort sort;
        if (sortDir.equalsIgnoreCase("asc")) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }

        Pageable p = PageRequest.of(pageNumber, pageSize, sort);
        Page<Movie> movies = movieRepository.findAll(p);
        Page<MovieResponse> movieResponses = movies.map(movie -> {
            MovieResponse dto = new MovieResponse();
            dto.setId(movie.getId());
            dto.setTitle(movie.getTitle());
            dto.setDescription(movie.getDescription());
            dto.setPosterUrl(rootLink.getPosterLink(movie.getTitle()));
            List<EpisodeResponse> episodeResponses = movie.getEpisodes().stream().map(episode -> {
                EpisodeResponse dto1 = new EpisodeResponse();
                dto1.setId(episode.getId());
                dto1.setEpisodeNumber(episode.getEpisodeNumber());
                dto1.setTitle(episode.getTitle());
                dto1.setDescription(episode.getDescription());
                dto1.setClipUrl(rootLink.getEpisodeLink(dto1.getTitle(), dto1.getEpisodeNumber()));
                return dto1;
            }).collect(Collectors.toList());
            dto.setEpisodeResponses(episodeResponses);
            dto.setEpisodesSize(dto.getEpisodeResponses().size());
            dto.setCategories(movie.getCategories());
            return dto;
        });
        return movieResponses.getContent();
    }
    @Override
    public MovieResponse getMovie(int id) {

        Movie movie= movieRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found movie with id " + id));
        MovieResponse movieResponse = new MovieResponse();
        movieResponse.setId(movie.getId());
        movieResponse.setTitle(movie.getTitle());
        movieResponse.setDescription(movie.getDescription());
        movieResponse.setPosterUrl(rootLink.getPosterLink(movieResponse.getTitle()));
        List<Episode> episodes = movie.getEpisodes();
        List<EpisodeResponse> episodeResponses = movie.getEpisodes().stream().map(
                episode -> {
                    EpisodeResponse dto = new EpisodeResponse();
                    dto.setEpisodeNumber(episode.getEpisodeNumber());
                    dto.setId(episode.getId());
                    dto.setTitle(episode.getTitle());
                    dto.setDescription(episode.getDescription());
                    dto.setClipUrl(rootLink.getEpisodeLink(dto.getTitle(), dto.getEpisodeNumber()));
                    return dto;
                }
        ).collect(Collectors.toList());
        movieResponse.setEpisodeResponses(episodeResponses);
        movieResponse.setCategories(movie.getCategories());
        return movieResponse;
    }
    @Override
    public byte[] getImageMovie(int movieId) throws IOException {

        Dotenv dotenv = Dotenv.load();
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new ResourceNotFoundException("not found movie with id " + movieId));
        String folderPath = dotenv.get("FOLDERPATH");
        String fileName = movie.getImageFileName();
        Path path = Paths.get(folderPath + fileName);
        return Files.readAllBytes(path);
    }

    @Override
    public List<MovieResponse> getMoviesByCategory(int categoryId, int pageNumber, int pageSize, String sortBy, String sortDir) {

        Sort sort;
        if(sortDir.equalsIgnoreCase("asc"))
        {
            sort = Sort.by(sortBy).ascending();
        }
        else
            sort = Sort.by(sortBy).descending();
        Pageable p = PageRequest.of(pageNumber, pageSize, sort);
        Page<Movie> movies = movieRepository.findByCategories_Id(categoryId, p);
        Page<MovieResponse> movieResponses = movies.map(movie -> {
            MovieResponse dto = new MovieResponse();
            dto.setId(movie.getId());
            dto.setTitle(movie.getTitle());
            dto.setDescription(movie.getDescription());
            dto.setPosterUrl(rootLink.getPosterLink(dto.getTitle()));
            List<EpisodeResponse> eps = movie.getEpisodes().stream().map(episode -> {
                EpisodeResponse dto1 = new EpisodeResponse();
                dto1.setId(episode.getId());
                dto1.setDescription(episode.getDescription());
                dto1.setEpisodeNumber(episode.getEpisodeNumber());
                dto1.setTitle(episode.getTitle());
                dto1.setClipUrl(rootLink.getEpisodeLink(dto1.getTitle(), dto1.getEpisodeNumber()));
                return dto1;
            }).collect(Collectors.toList());
            dto.setEpisodeResponses(eps);
            dto.setCategories(movie.getCategories());
            return dto;
        });
        return movieResponses.getContent();
    }

    @Override
    public MovieRequest creatMovie(MovieRequest movieRequest) {
        Movie movie = new Movie();
        movie.setTitle(movieRequest.getTitle());
        movie.setDescription(movieRequest.getDescription());
        List<Category> categories = movieRequest.getCategories().stream().map(category -> {
            Category dto = new Category();
            dto.setId(category.getId());
            return  dto;
        }).collect(Collectors.toList());
        movie.setCategories(categories);
        movieRepository.save(movie);
        return movieRequest;
    }

    @Override
    public List<MovieRequest> createMovies(List<MovieRequest> movieRequests) {
        List<Movie> movies = movieRequests.stream().map(
                movieRequest -> {
                    Movie dto = new Movie();
                    dto.setTitle(movieRequest.getTitle());
                    dto.setDescription(movieRequest.getDescription());
                    List<Category> categories = movieRequest.getCategories().stream().map(categoryRequest -> {
                        Category dto1 = new Category();
                        dto1.setId(categoryRequest.getId());
                        return dto1;
                    }).collect(Collectors.toList());
                    dto.setCategories(categories);
                    movieRepository.save(dto);
                    return dto;
                }
        ).collect(Collectors.toList());
        return movieRequests;
    }

    @Override
    public Movie updateMovie(Movie movie) {
        movieRepository.save(movie);
        return movie;
    }

    @Override
    public String deleteMovie(int id) {
        movieRepository.deleteById(id);
        return "Deleted film with id: " + id;
    }
}
