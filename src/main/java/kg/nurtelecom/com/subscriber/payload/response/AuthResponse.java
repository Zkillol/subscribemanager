package kg.nurtelecom.com.subscriber.payload.response;

public record AuthResponse(
        String token,
        String type
) {
}