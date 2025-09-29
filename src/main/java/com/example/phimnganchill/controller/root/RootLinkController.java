package com.example.phimnganchill.controller.root;

import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

public interface RootLinkController {
    @PostMapping()
    public ResponseEntity<String> updateRootLink(@RequestParam String newRootLink);

    @GetMapping()
        ResponseEntity<String> getRootLink();



}
