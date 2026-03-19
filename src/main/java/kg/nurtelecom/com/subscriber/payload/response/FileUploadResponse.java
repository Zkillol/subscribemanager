package kg.nurtelecom.com.subscriber.payload.response;


public record FileUploadResponse(
        Long subscriberId,
        String fileName,
        String filePath,
        String message
) {
}