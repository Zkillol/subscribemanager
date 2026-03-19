package kg.nurtelecom.com.subscriber.payload.response;

import java.math.BigDecimal;

public record BalanceResponse(
        Long subscriberId,
        BigDecimal balance,
        String message
) {
}