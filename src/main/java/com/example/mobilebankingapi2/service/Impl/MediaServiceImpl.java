package com.example.mobilebankingapi2.service.Impl;

import com.example.mobilebankingapi2.domain.Media;
import com.example.mobilebankingapi2.dto.MediaResponse;
import com.example.mobilebankingapi2.mapper.MediaMapper;
import com.example.mobilebankingapi2.repository.MediaRepository;
import com.example.mobilebankingapi2.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {

    private final MediaRepository mediaRepository;
    private final MediaMapper mediaMapper;

    @Value("${media.server-path}")
    private String serverPath;

    @Value("${media.base-uri}")
    private String mediaUri;

    @Value("${download.folder-path}")
    private String downloadPath;


    @Override
    public MediaResponse upload(MultipartFile file) {

        String name = UUID.randomUUID().toString();

        int lastIndex = Objects.requireNonNull(file.getOriginalFilename())
                .lastIndexOf(".");

        String extension = file.getOriginalFilename()
                .substring(lastIndex + 1);

        // Create path object
        Path path = Paths.get(serverPath + String.format("%s.%s", name, extension));

        try {
            Files.copy(file.getInputStream(), path);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Could not upload file ");
        }


        Media media = new Media();
        media.setName(name);
        media.setIsDeleted(false);
        media.setExtension(extension);
        media.setMimeTypeFile(file.getContentType());


        media = mediaRepository.save(media);

        return MediaResponse.builder()
                .name(media.getName())
                .mimeTypeFile(media.getMimeTypeFile())
                .size(file.getSize())
                .uri(mediaUri + String.format("%s.%s", name, extension))
                .build();
    }




    public List<MediaResponse> uploadMultiple(List<MultipartFile> files) {

       List<Media> medias = new ArrayList<>();
       List<Path> savedPaths = new ArrayList<>();
       List<MediaResponse> mediaResponses = new ArrayList<>();

       for(MultipartFile file : files){
           String fileName = file.getOriginalFilename();
           String name = UUID.randomUUID().toString();
           int lastIndex = Objects.requireNonNull(file.getOriginalFilename()).lastIndexOf(".");
           String extension = file.getOriginalFilename().substring(lastIndex + 1);
           Path path = Paths.get(serverPath + String.format("%s.%s", name, extension));

           if(fileName == null || !fileName.contains(".")){
               cleanupFiles(savedPaths);
               throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                       "Invalid file name");
           }

           try{
               Files.copy(file.getInputStream(), path);
               savedPaths.add(path);
           } catch (IOException e) {
               cleanupFiles(savedPaths);
               throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                       "Could not upload file...!");
           }

           Media media = new Media();
           media.setName(name);
           media.setIsDeleted(false);
           media.setExtension(extension);
           media.setMimeTypeFile(file.getContentType());

           medias.add(media);
           mediaResponses.add(mediaMapper.toMediaResponse(media, file, mediaUri));
       }

        return mediaResponses;
    }




    // Handle Clean up file
    private void cleanupFiles(List<Path> paths) {
        for (Path path : paths) {
            try {
                Files.deleteIfExists(path); // built-in Java method
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Error during upload files...");
            } catch (IOException e) {
                System.out.println("Failed to delete file during rollback: " + path.getFileName());
            }
        }
    }





    @Override
    public Resource download(String fileNameWithExtension) {

        Path sourceFile = Paths.get(serverPath).resolve(fileNameWithExtension).normalize();
        Path targetFile = Paths.get(downloadPath).resolve(fileNameWithExtension).normalize();

        if(!Files.exists(sourceFile)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "File not found");
        }

        if(mediaRepository.existsByFileNameWithExtension(fileNameWithExtension, downloadPath)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "File is already downloaded");
        }

        try{
            Files.createDirectories(targetFile.getParent());

            Files.copy(sourceFile, targetFile, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

            Resource resource = new UrlResource(sourceFile.toUri());

            if(resource.exists() && resource.isReadable()){
                return resource;
            }
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Could not read the file...");
        }

        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                "File could not be downloaded");
    }


    @Override
    public void deleteMediaFile(String fileNameWithExtension) {

        if(fileNameWithExtension == null || !fileNameWithExtension.contains(".")){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid file name");
        }

        if(!mediaRepository.existsByFileNameWithExtension(fileNameWithExtension, serverPath)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "File not found");
        }

        Path path = Paths.get(serverPath, fileNameWithExtension);

        try {
            Files.delete(path);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Could not delete file");
        }

    }
}
