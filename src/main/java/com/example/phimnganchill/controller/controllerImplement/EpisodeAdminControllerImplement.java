package com.example.phimnganchill.controller.controllerImplement;

import com.example.phimnganchill.controller.adminController.EpisodeAdminController;
import com.example.phimnganchill.dto.request.EpisodeRequest;
import com.example.phimnganchill.service.EpisodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/episode")
public class EpisodeAdminControllerImplement implements EpisodeAdminController {
    @Autowired
    EpisodeService episodeService;
    @Override
    public ResponseEntity<EpisodeRequest> creatEpisode(EpisodeRequest episodeRequest) {
        return new ResponseEntity<>(episodeService.creatEpisode(episodeRequest), HttpStatus.OK) ;
    }

    @Override
    public ResponseEntity<EpisodeRequest> updateEpisode(EpisodeRequest episodeRequest) {
        return null;
    }
    @Override
    public ResponseEntity<?> deleteEpisode(int episodeId) {
        return null;
    }
}
