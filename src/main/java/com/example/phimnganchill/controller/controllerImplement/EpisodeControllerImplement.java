package com.example.phimnganchill.controller.controllerImplement;

import com.example.phimnganchill.controller.EpisodeController;
import com.example.phimnganchill.dto.response.EpisodeResponse;
import com.example.phimnganchill.model.Episode;
import com.example.phimnganchill.service.EpisodeService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.List;
@RestController
@RequestMapping("/episode")
public class EpisodeControllerImplement implements EpisodeController {
    @Autowired
    EpisodeService episodeService;
    @Override
    public ResponseEntity<List<EpisodeResponse>> getEpisodes(int movieId, Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        return new ResponseEntity<>(episodeService.getEpisodes(movieId,pageNumber, pageSize, sortBy, sortDir), HttpStatus.OK);
    }
    @Override
    public ResponseEntity<byte[]> getImageEpisode(int episodeId) throws IOException {
        return new ResponseEntity<>(episodeService.getImageEpisode(episodeId), HttpStatus.OK);
    }
    @Override
    public ResponseEntity<Resource> streamVideo(int episodeId, String rangeHeader) throws IOException {
        return episodeService.streamVideo(episodeId, rangeHeader);
    }
    private final RestTemplate restTemplate = new RestTemplate();
    @Override
    public ResponseEntity<byte[]> proxyVideo(HttpServletRequest request) {
        String videoUrl = "https://embed.api.video/vod/vi3wSGTde7mQuhRpw5NTeO3w";

        HttpHeaders headers = new HttpHeaders();
        String range = request.getHeader(HttpHeaders.RANGE);
        if (range != null) {
            headers.set(HttpHeaders.RANGE, range);
        }

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<byte[]> response = restTemplate.exchange(
                videoUrl,
                HttpMethod.GET,
                entity,
                byte[].class
        );

        // Forward lại toàn bộ headers quan trọng cho client
        HttpHeaders responseHeaders = new HttpHeaders();
        response.getHeaders().forEach((key, value) -> responseHeaders.put(key, value));

        return new ResponseEntity<>(
                response.getBody(),
                responseHeaders,
                response.getStatusCode()
        );

    }
}
