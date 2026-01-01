package com.reel.reeltoshorts.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.reel.reeltoshorts.service.ReelDownloadService;
import com.reel.reeltoshorts.service.VideoProcessService;

@RestController
@RequestMapping("/api")
public class ReelController {
	private final ReelDownloadService downloadService;
    private final VideoProcessService processService;

    public ReelController(ReelDownloadService downloadService,
                           VideoProcessService processService) {
        this.downloadService = downloadService;
        this.processService = processService;
    }

    @PostMapping("/convert")
    public ResponseEntity<String> convert(@RequestParam String reelUrl) {

        String downloaded = downloadService.downloadReel(reelUrl);
        String processed = processService.convertToShort(downloaded);

        return ResponseEntity.ok("Created at: " + processed);
    }
    
}
