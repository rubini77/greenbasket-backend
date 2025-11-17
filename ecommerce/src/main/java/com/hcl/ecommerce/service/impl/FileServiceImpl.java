package com.hcl.ecommerce.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.hcl.ecommerce.service.FileService;

/**
 * Service implementation for file operations including image upload
 * and resource retrieval from the file system.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Service
public class FileServiceImpl implements FileService {

    /**
     * Uploads an image file to the specified directory path.
     * Generates a unique filename using UUID to prevent naming conflicts.
     * 
     * @param path the directory path where the image will be stored
     * @param file the multipart file containing the image data
     * @return the generated unique filename
     * @throws IOException if file operations fail or directory cannot be created
     */
    @Override
    public String uploadImage(String path, MultipartFile file) throws IOException {
        String originalFileName = file.getOriginalFilename();
        String randomId = UUID.randomUUID().toString();
        String fileName = randomId.concat(originalFileName.substring(originalFileName.lastIndexOf('.')));
        String filePath = path + File.separator + fileName;

        File folder = new File(path);
        if (!folder.exists()) {
            folder.mkdir();
        }

        Files.copy(file.getInputStream(), Paths.get(filePath));

        return fileName;
    }

    /**
     * Retrieves a file resource as an input stream from the specified path.
     * 
     * @param path the directory path where the file is stored
     * @param fileName the name of the file to retrieve
     * @return input stream for reading the file content
     * @throws FileNotFoundException if the specified file does not exist
     */
    @Override
    public InputStream getResource(String path, String fileName) throws FileNotFoundException {
        String filePath = path + File.separator + fileName;
        InputStream inputStream = new FileInputStream(filePath);
        return inputStream;
    }
}