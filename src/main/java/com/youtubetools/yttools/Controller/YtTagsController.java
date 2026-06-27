package com.youtubetools.yttools.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.youtubetools.yttools.Model.SearchVideo;
import com.youtubetools.yttools.Service.YtService;

@Controller
@RequestMapping("/youtube")
public class YtTagsController {

    private final YtService ytService;

    public YtTagsController(YtService ytService) {
        this.ytService = ytService;
    }

    @Value("${youtube.api.key}")
    private String apiKey;

    private boolean apiValidation() {
        if (apiKey == null || apiKey.isEmpty()) {
            return false;
        }
        return true;
    }

    @PostMapping("/search")
    public String videoTags(@RequestParam("videoTitle") String videoTitle, Model model) {

        if (!apiValidation()) {
            model.addAttribute("error", "API not configured");
            return "home";
        }

        if (videoTitle == null || videoTitle.isEmpty()) {
            model.addAttribute("error", "Title not valid");
            return "home";
        }

        try {
            SearchVideo result = ytService.searchVideos(videoTitle);
            model.addAttribute("primaryVideo", result.getPrimaryVideo());
            model.addAttribute("relatedVideos", result.getRelatedVideo());
            return "home";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "home";
        }
        // return "home";
    }
}
