package com.youtubetools.yttools.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.youtubetools.yttools.Service.ThumbnailService;

@Controller
public class ThumbnailController {

    private final ThumbnailService service;

    public ThumbnailController(ThumbnailService service) {
        this.service = service;
    }

    @GetMapping("/thumbnail")
    public String getThumbnail() {
        return "thumbnail";
    }

    @PostMapping("/get-thumbnail")
    public String showThumbnail(@RequestParam("videoUrlOrId") String videoUrlOrId, Model model) {
        String VideoId = service.extractVideoId(videoUrlOrId);
        if (VideoId == null) {
            model.addAttribute("error", "Invalid Youtube Video URL");
            return "thumbnail";
        }

        String thumbnailurl = "https://img.youtube.com/vi/" + VideoId + "/maxresdefault.jpg";
        model.addAttribute("thumbnailUrl", thumbnailurl);
        model.addAttribute("videoId", VideoId);
        return "thumbnail";
    }
}
