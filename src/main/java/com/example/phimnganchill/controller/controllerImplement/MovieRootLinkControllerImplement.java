package com.example.phimnganchill.controller.controllerImplement;

import com.example.phimnganchill.controller.MovieRootLinkController;
import com.example.phimnganchill.controller.root.RootLinkController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/root-movies")
public class MovieRootLinkControllerImplement implements MovieRootLinkController {
    public final RootLinkControllerImplement rootLinkComtroller;

    public MovieRootLinkControllerImplement(RootLinkControllerImplement rootLinkComtroller) {
        this.rootLinkComtroller = rootLinkComtroller;
    }


    @Override
    public ResponseEntity<String> getEpisodeLink(String movieName, String episode) {
        String rootLink = rootLinkComtroller.getRootLink().getBody();
        String fullLink = rootLink + movieName + episode + ".mp4";
        return new ResponseEntity<>(fullLink, HttpStatus.OK);
    }
}
