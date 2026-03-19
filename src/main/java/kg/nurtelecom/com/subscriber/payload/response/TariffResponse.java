package kg.nurtelecom.com.subscriber.payload.response;

import java.math.BigDecimal;

public record TariffResponse(
        Long id,
        String name,
        BigDecimal monthlyFee,
        Integer internetGb,
        Integer minutes,
        Integer smsCount
) {
}