package kg.nurtelecom.com.subscriber.payload.request;

import jakarta.validation.constraints.NotNull;

public record ChangeTariffRequest(

        @NotNull(message = "Tariff id is required")
        Long tariffId
) {
}
