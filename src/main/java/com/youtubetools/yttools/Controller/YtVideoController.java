package com.youtubetools.yttools.Controller;

import com.youtubetools.yttools.Model.VideoDetails;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.youtubetools.yttools.Service.ThumbnailService;
import com.youtubetools.yttools.Service.YtService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class YtVideoController {
    private final YtService ytService;
    private final ThumbnailService thumbnailService;

    @GetMapping("/youtube/video-details")
    public String showVideoForm() {
        return "video-details";
    }

    @PostMapping("/youtube/video-details")
    public String fetchVideoDetails(@RequestParam String videoUrlOrId, Model model) {
        String videoId = thumbnailService.extractVideoId(videoUrlOrId);

        if (videoId == null || videoId.isEmpty()) {
            model.addAttribute("error", "Invalid video URL or ID");
            return "video-details";
        }

        VideoDetails videoDetails = ytService.getVideoDetails(videoId);
        if (videoDetails == null) {
            model.addAttribute("error", "Video not found");
            return "video-details";
        } else {
            model.addAttribute("videoDetails", videoDetails);
        }
        model.addAttribute("videoUrlOrId", videoUrlOrId);
        return "video-details"; // Return the view name for displaying video details
    }
}
