package kg.nurtelecom.com.subscriber.mapper;

import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;
import kg.nurtelecom.com.subscriber.entity.Tariff;
import org.springframework.stereotype.Component;

@Component
public class TariffMapper {

    public TariffResponse toResponse(Tariff tariff) {
        return new TariffResponse(
                tariff.getId(),
                tariff.getName(),
                tariff.getMonthlyFee(),
                tariff.getInternetGb(),
                tariff.getMinutes(),
                tariff.getSmsCount()
        );
    }
}