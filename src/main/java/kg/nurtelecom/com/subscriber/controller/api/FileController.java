package kg.nurtelecom.com.subscriber.controller.api;

import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.exception.EntityNotFoundException;
import kg.nurtelecom.com.subscriber.payload.response.FileUploadResponse;
import kg.nurtelecom.com.subscriber.repository.jpa.SubscriberRepository;
import kg.nurtelecom.com.subscriber.service.FileStorageService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/subscribers")
public class FileController {

    private final FileStorageService fileStorageService;
    private final SubscriberRepository subscriberRepository;

    public FileController(
            FileStorageService fileStorageService,
            SubscriberRepository subscriberRepository
    ) {
        this.fileStorageService = fileStorageService;
        this.subscriberRepository = subscriberRepository;
    }

    @PostMapping("/my/photo")
    @Transactional
    public ResponseEntity<FileUploadResponse> uploadMyPhoto(
            @RequestParam("file") MultipartFile file,
            Authentication authentication
    ) {
        Subscriber subscriber = subscriberRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new EntityNotFoundException("Subscriber profile not found"));

        if (subscriber.getPhotoPath() != null && !subscriber.getPhotoPath().isBlank()) {
            fileStorageService.delete(subscriber.getPhotoPath());
        }

        String filePath = fileStorageService.save(file);
        subscriber.setPhotoPath(filePath);
        subscriberRepository.save(subscriber);

        return ResponseEntity.ok(new FileUploadResponse(
                subscriber.getId(),
                file.getOriginalFilename(),
                filePath,
                "Photo uploaded successfully"
        ));
    }

    @DeleteMapping("/my/photo")
    @Transactional
    public ResponseEntity<FileUploadResponse> deleteMyPhoto(Authentication authentication) {
        Subscriber subscriber = subscriberRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new EntityNotFoundException("Subscriber profile not found"));

        String photoPath = subscriber.getPhotoPath();

        if (photoPath == null || photoPath.isBlank()) {
            throw new EntityNotFoundException("Subscriber photo not found");
        }

        fileStorageService.delete(photoPath);
        subscriber.setPhotoPath(null);
        subscriberRepository.save(subscriber);

        return ResponseEntity.ok(new FileUploadResponse(
                subscriber.getId(),
                null,
                null,
                "Photo deleted successfully"
        ));
    }

    @GetMapping("/my/photo")
    public ResponseEntity<byte[]> getMyPhoto(Authentication authentication) throws IOException {
        Subscriber subscriber = subscriberRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new EntityNotFoundException("Subscriber profile not found"));

        if (subscriber.getPhotoPath() == null || subscriber.getPhotoPath().isBlank()) {
            throw new EntityNotFoundException("Subscriber photo not found");
        }

        byte[] bytes = fileStorageService.readFileAsBytes(subscriber.getPhotoPath());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline")
                .contentType(getMediaType(subscriber.getPhotoPath()))
                .body(bytes);
    }

    @GetMapping("/{id}/photo")
    public ResponseEntity<byte[]> getSubscriberPhoto(@PathVariable Long id) throws IOException {
        Subscriber subscriber = subscriberRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber not found"));

        if (subscriber.getPhotoPath() == null || subscriber.getPhotoPath().isBlank()) {
            throw new EntityNotFoundException("Subscriber photo not found");
        }

        byte[] bytes = fileStorageService.readFileAsBytes(subscriber.getPhotoPath());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline")
                .contentType(getMediaType(subscriber.getPhotoPath()))
                .body(bytes);
    }

    private MediaType getMediaType(String path) {
        String lower = path.toLowerCase();

        if (lower.endsWith(".png")) {
            return MediaType.IMAGE_PNG;
        }
        if (lower.endsWith(".gif")) {
            return MediaType.IMAGE_GIF;
        }
        if (lower.endsWith(".webp")) {
            return MediaType.parseMediaType("image/webp");
        }

        return MediaType.IMAGE_JPEG;
    }
}