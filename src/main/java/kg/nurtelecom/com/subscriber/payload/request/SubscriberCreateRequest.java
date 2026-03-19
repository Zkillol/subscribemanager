package kg.nurtelecom.com.subscriber.payload.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record SubscriberCreateRequest(

        @NotBlank(message = "Full name is required")
        String fullName,

        @NotBlank(message = "Phone number is required")
        String phoneNumber,

        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "PIN is required")
        String pin,

        @NotNull(message = "Tariff id is required")
        Long tariffId
) {
}