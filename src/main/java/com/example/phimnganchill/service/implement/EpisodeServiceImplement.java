package com.example.phimnganchill.service.implement;

import com.example.phimnganchill.config.Exception.ResourceNotFoundException;
import com.example.phimnganchill.dto.request.EpisodeRequest;
import com.example.phimnganchill.dto.response.EpisodeResponse;
import com.example.phimnganchill.model.Episode;
import com.example.phimnganchill.model.Movie;
import com.example.phimnganchill.repository.EpisodeRepository;
import com.example.phimnganchill.repository.MovieRepository;
import com.example.phimnganchill.service.EpisodeService;
import com.example.phimnganchill.service.helper.RootLink;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
@Service
public class EpisodeServiceImplement implements EpisodeService {
    @Autowired
    MovieRepository movieRepository;
    @Autowired
    RootLink rootLink;
    @Autowired
    EpisodeRepository episodeRepository;
    Dotenv dotenv = Dotenv.load();
    @Override
    public List<EpisodeResponse> getEpisodes(int movieId, int pageNumber, int pageSize, String sortBy, String sortDir) {
        Sort sort;
        if (sortDir.equalsIgnoreCase("asc")) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }

        Pageable p = PageRequest.of(pageNumber, pageSize, sort);
        Page<Episode> episodePage = episodeRepository.findByMovie_id(movieId, p);
        Page<EpisodeResponse> episodeResponses = episodePage.map(episode ->
        {
            EpisodeResponse dto = new EpisodeResponse();
            dto.setId(episode.getId());
            dto.setEpisodeNumber(episode.getEpisodeNumber());
            dto.setTitle(episode.getTitle());
            dto.setClipUrl(rootLink.getEpisodeLink(dto.getTitle(), dto.getEpisodeNumber()));
            dto.setDescription(episode.getDescription());
        return dto;
        }
        );
        return episodeResponses.getContent();
    }

    @Override
    public byte[] getImageEpisode(int episodeId) throws IOException {
        Episode episode = episodeRepository.findById(episodeId).orElseThrow(() -> new ResourceNotFoundException("Not found Episode with id: " + episodeId));
        String folderPath = dotenv.get("FOLDERPATH");
        String imageFileName = episode.getImageFileName();
        Path path = Paths.get(folderPath + imageFileName);
        return Files.readAllBytes(path);
    }
    @Override
    public ResponseEntity<Resource> streamVideo(int episodeId, String rangeHeader) throws IOException {
        Episode episode = episodeRepository.findById(episodeId).orElseThrow(
                () ->new ResourceNotFoundException("Not found Episode with id: " + episodeId));
        String clipFolderPath = dotenv.get("CLIPFOLDERPATH");
        String clipFileName = episode.getClipFileName();

        File file = new File(clipFolderPath + clipFileName);
        long fileLength = file.length();

        if (!file.exists()) {
            throw  new ResourceNotFoundException("File not found");
        }

        long start = 0;
        long end = fileLength - 1;

        if (rangeHeader != null && rangeHeader.startsWith("bytes=")) {
            String[] ranges = rangeHeader.replace("bytes=", "").split("-");
            if (!ranges[0].isEmpty()) {
                start = Long.parseLong(ranges[0]);
            }
            if (ranges.length > 1 && !ranges[1].isEmpty()) {
                end = Long.parseLong(ranges[1]);
            }
        }

        long rangeLength = end - start + 1;

        RandomAccessFile raf = new RandomAccessFile(file, "r");
        raf.seek(start);
        InputStream inputStream = new InputStream() {
            private long remaining = rangeLength;

            @Override
            public int read() throws IOException {
                if (remaining <= 0) return -1;
                int b = raf.read();
                if (b != -1) remaining--;
                return b;
            }

            @Override
            public int read(byte[] b, int off, int len) throws IOException {
                if (remaining <= 0) return -1;
                if (len > remaining) len = (int) remaining;
                int bytesRead = raf.read(b, off, len);
                if (bytesRead > 0) remaining -= bytesRead;
                return bytesRead;
            }

            @Override
            public void close() throws IOException {
                raf.close();
            }
        };

        InputStreamResource resource = new InputStreamResource(inputStream);

        return ResponseEntity.status(rangeHeader == null ? HttpStatus.OK : HttpStatus.PARTIAL_CONTENT)
                .contentType(MediaType.valueOf("video/mp4"))
                .contentLength(rangeLength)
                .header("Content-Range", "bytes " + start + "-" + end + "/" + fileLength)
                .body(resource);
    }
    @Override
    public EpisodeRequest creatEpisode(EpisodeRequest episodeRequest) {
        Movie movie = movieRepository.findById(episodeRequest.getMovieId()).orElseThrow(()-> new ResourceNotFoundException("Not found movie with id: " + episodeRequest.getMovieId()));
        Episode episode = new Episode();
        episode.setMovie(movie);
        episode.setTitle(movie.getTitle());
        episode.setEpisodeNumber(episodeRequest.getEpisodeNumber());
        episode.setDescription(episodeRequest.getDescription());
        episodeRepository.save(episode);
        movie.getEpisodes().add(episode);
        movieRepository.save(movie);
        return episodeRequest;
    }
}

