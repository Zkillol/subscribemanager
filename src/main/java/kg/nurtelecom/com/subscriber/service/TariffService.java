package kg.nurtelecom.com.subscriber.service;

import kg.nurtelecom.com.subscriber.payload.request.CreateTariffRequest;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;

import java.util.List;

public interface TariffService {

    TariffResponse create(CreateTariffRequest request);

    List<TariffResponse> getAll();

    TariffResponse getById(Long id);
}