package com.reel.reeltoshorts.service;

import org.springframework.stereotype.Service;

@Service
public class ReelDownloadService {

    public String downloadReel(String reelUrl) {

        try {
            String output = "storage/downloads/reel.mp4";

            ProcessBuilder pb = new ProcessBuilder(
                "yt-dlp",
                "-f", "mp4",
                "-o", output,
                reelUrl
            );

            pb.inheritIO();
            Process process = pb.start();
            process.waitFor();

            return output;

        } catch (Exception e) {
            throw new RuntimeException("Download failed", e);
        }
    }
}

