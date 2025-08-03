package com.example.mobilebankingapi2.controller;

import com.example.mobilebankingapi2.dto.MediaResponse;
import com.example.mobilebankingapi2.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/medias")
public class MediaController {

    private final MediaService mediaService;

    @PostMapping
    public MediaResponse upload(@RequestPart MultipartFile file) {
        return mediaService.upload(file);
    }


    @PostMapping("/multiple")
    public List<MediaResponse> uploadMultipartFile(@RequestPart List<MultipartFile> file) {
        return mediaService.uploadMultiple(file);
    }



    @GetMapping("/download/{fileName:.+}")
    public void download(@PathVariable String fileName) {
        mediaService.download(fileName);
    }


    @DeleteMapping("/delete/{fileNameWithExtension:.+}")
    public void deleteMediaFile(@PathVariable String fileNameWithExtension) {
        mediaService.deleteMediaFile(fileNameWithExtension);
    }

}













