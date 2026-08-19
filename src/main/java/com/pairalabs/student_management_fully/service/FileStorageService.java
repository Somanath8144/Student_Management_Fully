package com.pairalabs.student_management_fully.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageService {

    private final String uploadDir = "uploads/";

    public String saveImage(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IOException("File is empty");
        }
        File folder = new File(uploadDir);

        if (!folder.exists()) {
            folder.mkdirs();
        }
        String fileName =
                UUID.randomUUID() + "-" +
                        file.getOriginalFilename();

        Path path = Paths.get(uploadDir, fileName);

        Files.copy(file.getInputStream(), path);

        return fileName;
    }

    }

