package com.example.mobilebankingapi2.repository;

import com.example.mobilebankingapi2.domain.Media;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public interface MediaRepository extends JpaRepository<Media, Integer> {

    default boolean existsByFileNameWithExtension(String fileNameWithExtension, String filePath) {
        Path path = Paths.get(filePath, fileNameWithExtension);
        return Files.exists(path);
    }


}
