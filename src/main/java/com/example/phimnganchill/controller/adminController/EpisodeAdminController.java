package com.example.phimnganchill.controller.adminController;

import com.example.phimnganchill.dto.request.EpisodeRequest;
import com.example.phimnganchill.model.Episode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

public interface EpisodeAdminController {
    @PostMapping("/")
    public ResponseEntity<EpisodeRequest> creatEpisode(@RequestBody EpisodeRequest episodeRequest);
    @PutMapping("/")
    public ResponseEntity<EpisodeRequest> updateEpisode(@RequestBody EpisodeRequest episodeRequest);
    @DeleteMapping("/")
    public ResponseEntity<?> deleteEpisode(@RequestParam int episodeId);
}
