package com.example.phimnganchill.dto.response;

import lombok.Data;

@Data
public class EpisodeResponse {
    int id;
    int episodeNumber;
    String title;
    String clipUrl;
    String description;
}
