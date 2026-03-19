package kg.nurtelecom.com.subscriber.payload.response;

import kg.nurtelecom.com.subscriber.entity.SubscriberStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SubscriberResponse(
        Long id,
        String fullName,
        String username,
        String phoneNumber,
        String email,
        BigDecimal balance,
        String status,
        String photoPath,
        TariffResponse tariff,
        LocalDateTime createdAt
) {
}