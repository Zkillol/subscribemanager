package kg.nurtelecom.com.subscriber.service;

import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;

import java.util.List;

public interface ManagerService {

    List<SubscriberResponse> getAllUsers();

    List<TariffResponse> getAllTariffs();
}