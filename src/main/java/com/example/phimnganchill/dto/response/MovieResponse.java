package com.example.phimnganchill.dto.response;

import com.example.phimnganchill.model.Category;
import com.example.phimnganchill.model.Episode;
import lombok.Data;

import java.util.List;
@Data
public class MovieResponse {
    int id;
    String title;
    String description;
    String posterUrl;
    int episodesSize;
    List<EpisodeResponse> episodeResponses;
    List<Category> categories;

}
