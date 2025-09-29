package com.example.phimnganchill.dto.request;

import lombok.Data;

@Data
public class EpisodeRequest {
    int movieId;
    int episodeNumber;
    String description;
    String clipUrl;
}
