package kg.nurtelecom.com.subscriber.service.impl;

import kg.nurtelecom.com.subscriber.exception.FileStorageException;
import kg.nurtelecom.com.subscriber.service.FileStorageService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final Path rootPath = Paths.get("uploads");

    @Override
    public String save(MultipartFile file) {
        try {
            if (file.isEmpty()) {
                throw new FileStorageException("File is empty");
            }

            if (!Files.exists(rootPath)) {
                Files.createDirectories(rootPath);
            }

            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path filePath = rootPath.resolve(fileName);

            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return filePath.toString();
        } catch (IOException e) {
            throw new FileStorageException("Failed to store file");
        }
    }


    public String delete(String filePath) {
        try {
            if (filePath == null || filePath.isBlank()) {
                throw new FileStorageException("File path is empty");
            }

            Path path = Paths.get(filePath);

            if (!Files.exists(path)) {
                throw new FileStorageException("File not found: " + filePath);
            }

            Files.delete(path);
            return filePath;

        } catch (Exception e) {
            throw new FileStorageException("Failed to delete file: " + filePath);
        }
    }
    @Override
    public byte[] readFileAsBytes(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        return Files.readAllBytes(path);
    }
}