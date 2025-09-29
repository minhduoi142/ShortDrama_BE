package com.example.phimnganchill.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public interface MovieRootLinkController {
    @GetMapping("{movieName}/episode/{episode}")
    public ResponseEntity<String> getEpisodeLink(@PathVariable String movieName, @PathVariable String episode);

}
