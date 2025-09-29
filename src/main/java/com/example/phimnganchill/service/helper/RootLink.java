package com.example.phimnganchill.service.helper;

import com.example.phimnganchill.controller.controllerImplement.RootLinkControllerImplement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class RootLink {
    public final RootLinkControllerImplement rootLinkComtroller;

    public RootLink(RootLinkControllerImplement rootLinkComtroller) {
        this.rootLinkComtroller = rootLinkComtroller;
    }
    public String getPosterLink(String title) {
        String rootLink = rootLinkComtroller.getRootLink().getBody();
        if(title != null) {
            title = title.replaceAll(" ", "_");
            String fullLink = rootLink + title + "/" + title + ".jpg";
            return fullLink;
        }
        else return "";
    }
    public String getEpisodeLink(String title, int episodeNumber) {
        title = title.replaceAll(" ", "_");
        String rootLink = rootLinkComtroller.getRootLink().getBody();
        String episode;
        episode = (String.format("%04d", episodeNumber));
        title = title.replaceAll(" ", "_");
        String fullLink = rootLink + title +"_"+ episode + ".mp4";
        return fullLink;
    }
}
