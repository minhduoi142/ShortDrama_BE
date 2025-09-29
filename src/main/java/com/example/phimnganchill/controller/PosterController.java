package com.example.phimnganchill.controller;

import com.example.phimnganchill.controller.controllerImplement.RootLinkControllerImplement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public interface PosterController {

    @GetMapping("/{movieName}")
    public ResponseEntity<String> getMoviePoster(@PathVariable String movieName);
}
