package com.example.phimnganchill.controller;

import com.example.phimnganchill.dto.response.EpisodeResponse;
import com.example.phimnganchill.model.Episode;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

public interface EpisodeController {
    @GetMapping("/all/{movieId}")
    public ResponseEntity<List<EpisodeResponse>> getEpisodes(@PathVariable int movieId, @RequestParam(value = "pageNumber", defaultValue = "0", required = false) Integer pageNumber
            , @RequestParam(value = "pageSize", defaultValue = "30", required = false)Integer pageSize,
                                                             @RequestParam(value = "sortBy", defaultValue = "episodeNumber", required = false) String sortBy,
                                                             @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir);
    @GetMapping("/image-episode/{episodeId}")
    public ResponseEntity<byte[]> getImageEpisode(@PathVariable int episodeId) throws IOException;
    @GetMapping("/{episodeId}")
    public ResponseEntity<Resource> streamVideo(
            @PathVariable int episodeId,
            @RequestHeader(value = "Range", required = false) String rangeHeader
    ) throws IOException;

    @GetMapping("/video")
    public ResponseEntity<byte[]> proxyVideo(HttpServletRequest request);

}
