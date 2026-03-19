package kg.nurtelecom.com.subscriber.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;

public interface FileStorageService {

    String save(MultipartFile file);

    String delete(String filePath);

    byte[] readFileAsBytes(String filePath) throws IOException;


}