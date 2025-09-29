package com.example.phimnganchill.controller.controllerImplement;

import com.example.phimnganchill.controller.PosterController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/poster")
public class PosterControllerImplement implements PosterController {
    @Autowired
    public final RootLinkControllerImplement rootLinkControllerImplement;
    PosterControllerImplement(RootLinkControllerImplement rootLinkControllerImplement)
    {
        this.rootLinkControllerImplement = rootLinkControllerImplement;
    }
    @Override
    public ResponseEntity<String> getMoviePoster(String movieName) {
        String rootLink = rootLinkControllerImplement.getRootLink().getBody();
        String fullLink = rootLink+ movieName+"/"+movieName+".jpg";
        return new ResponseEntity<>(fullLink, HttpStatus.OK);
    }
}
