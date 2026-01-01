package com.reel.reeltoshorts.service;

import org.springframework.stereotype.Service;

@Service
public class VideoProcessService {

    public String convertToShort(String inputPath) {

        try {
            String output = "storage/processed/short.mp4";

            ProcessBuilder pb = new ProcessBuilder(
                "ffmpeg",
                "-i", inputPath,
                "-vf", "scale=1080:1920",
                "-t", "60",
                "-y",
                output
            );

            pb.inheritIO();
            Process process = pb.start();
            process.waitFor();

            return output;

        } catch (Exception e) {
            throw new RuntimeException("Processing failed", e);
        }
    }
}
