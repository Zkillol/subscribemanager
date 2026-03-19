package kg.nurtelecom.com.subscriber.payload.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record UpdateTariffRequest(

        @NotBlank(message = "Tariff name is required")
        String name,

        @NotNull(message = "Monthly fee is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Monthly fee must be greater than 0")
        BigDecimal monthlyFee,

        @NotNull(message = "Internet GB is required")
        @Min(value = 0, message = "Internet GB cannot be negative")
        Integer internetGb,

        @NotNull(message = "Minutes are required")
        @Min(value = 0, message = "Minutes cannot be negative")
        Integer minutes,

        @NotNull(message = "SMS count is required")
        @Min(value = 0, message = "SMS count cannot be negative")
        Integer smsCount
) {
}