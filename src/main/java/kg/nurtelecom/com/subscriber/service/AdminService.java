package kg.nurtelecom.com.subscriber.service;

import kg.nurtelecom.com.subscriber.payload.request.CreateTariffRequest;
import kg.nurtelecom.com.subscriber.payload.request.UpdateTariffRequest;
import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;

import java.util.List;

public interface AdminService {

    List<SubscriberResponse> getAllUsers();

    List<TariffResponse> getAllTariffs();

    TariffResponse createTariff(CreateTariffRequest request);

    TariffResponse updateTariff(Long id, UpdateTariffRequest request);
}