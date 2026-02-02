package com.computerseekho.api.service;

import com.computerseekho.api.config.FileStorageProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;


@Service
public class FileStorageServices {

    private final Path baseUploadPath;

    @Autowired
    public FileStorageServices(FileStorageProperties properties) {
        this.baseUploadPath = Paths.get(properties.getUploadDir())
                .toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.baseUploadPath);
            System.out.println("✅ Upload base folder: " + this.baseUploadPath);
        } catch (Exception ex) {
            throw new RuntimeException("Could not create upload directory", ex);
        }
    }

    private String storeFile(MultipartFile file, String folder, String fileName) {
        try {
            Path folderPath = baseUploadPath.resolve(folder);
            Files.createDirectories(folderPath);

            Path targetLocation = folderPath.resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            return "/uploads/" + folder + "/" + fileName;

        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }

    // Staff image
    public String storeStaffImage(MultipartFile file, String staffUsername) {
        String extension = getExtension(file);
        String fileName = "staff_" + staffUsername + "_" + System.currentTimeMillis() + extension;
        return storeFile(file, "staff", fileName);
    }

    //Course image
    public String storeCourseImage(MultipartFile file, String courseName) {
        String extension = getExtension(file);
        String fileName = "course_" + courseName.replaceAll("\\s+", "_") + "_" + System.currentTimeMillis() + extension;
        return storeFile(file, "courses", fileName);
    }

    // Batch image
    public String storeBatchImage(MultipartFile file, String batchName) {
        String extension = getExtension(file);
        String fileName = "batch_" + batchName.replaceAll("\\s+", "_") + "_" + System.currentTimeMillis() + extension;
        return storeFile(file, "batches", fileName);
    }

    private String getExtension(MultipartFile file) {
        String original = StringUtils.cleanPath(file.getOriginalFilename());
        return original.contains(".") ? original.substring(original.lastIndexOf(".")) : "";
    }

    public boolean isValidFileSize(MultipartFile file) {
        long maxFileSize = 5 * 1024 * 1024;
        return file.getSize() <= maxFileSize;
    }

    public Path getFileStorageLocation() {
        return baseUploadPath;
    }
}
