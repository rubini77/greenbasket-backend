package com.hcl.ecommerce.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.springframework.web.multipart.MultipartFile;

/**
 * Service interface for file operations including image upload
 * and resource retrieval.
 * 
 * @author Rubini S
 * @version 1.0
 */
public interface FileService {
    
    String uploadImage(String path, MultipartFile file) throws IOException;
    
    InputStream getResource(String path, String fileName) throws FileNotFoundException;
}