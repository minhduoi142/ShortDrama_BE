package com.example.phimnganchill.service;

import com.example.phimnganchill.dto.request.EpisodeRequest;
import com.example.phimnganchill.dto.response.EpisodeResponse;
import com.example.phimnganchill.model.Episode;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

@Service
public interface EpisodeService {
    public List<EpisodeResponse> getEpisodes(int movieId, int pageNumber,
                                             int pageSize, String sortBy,
                                             String sortDir);

    public byte[] getImageEpisode(int episodeId) throws IOException;

    public ResponseEntity<Resource> streamVideo(int episodeId, String rangeHeader) throws IOException;

    public EpisodeRequest creatEpisode(@RequestBody EpisodeRequest episodeRequest);

}
