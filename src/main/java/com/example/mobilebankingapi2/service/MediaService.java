package com.example.mobilebankingapi2.service;

import com.example.mobilebankingapi2.dto.MediaResponse;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MediaService {

    MediaResponse upload(MultipartFile file);

    List<MediaResponse> uploadMultiple(List<MultipartFile> files);

    Resource download(String fileNameWithExtension);

    void deleteMediaFile(String fileNameWithExtension);

}
