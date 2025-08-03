package com.example.mobilebankingapi2.mapper;

import com.example.mobilebankingapi2.domain.Media;
import com.example.mobilebankingapi2.dto.MediaResponse;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Mapper(componentModel = "spring")
public interface MediaMapper {

    default MediaResponse toMediaResponse(Media media, MultipartFile file, String mediaUri) {
        String name = media.getName();
        String extension = media.getExtension();

        return MediaResponse.builder()
                .name(name)
                .mimeTypeFile(media.getMimeTypeFile())
                .size(file.getSize())
                .uri(mediaUri + String.format("%s.%s", name, extension))
                .build();
    }

}
