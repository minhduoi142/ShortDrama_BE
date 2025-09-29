package com.example.phimnganchill.controller.controllerImplement;

import com.example.phimnganchill.controller.root.RootLinkController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rootlink")
public class RootLinkControllerImplement implements RootLinkController {
    private String rootLink;
    @Override
    public ResponseEntity<String> updateRootLink(String newRootLink) {
        {
            this.rootLink = newRootLink;
            return new ResponseEntity<>("Updated root link: " + newRootLink, HttpStatus.OK);
        }
    }
    @Override
    public ResponseEntity<String>getRootLink() {
        {
            return new ResponseEntity<>(this.rootLink, HttpStatus.OK);
        }
    }
}
