package kg.nurtelecom.com.subscriber.service;

import kg.nurtelecom.com.subscriber.payload.request.SubscriberCreateRequest;
import kg.nurtelecom.com.subscriber.payload.request.SubscriberUpdateRequest;
import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;

import java.util.List;

public interface SubscriberService {

    SubscriberResponse create(SubscriberCreateRequest request);

    List<SubscriberResponse> getAll();

    SubscriberResponse getById(Long id);

    SubscriberResponse update(Long id, SubscriberUpdateRequest request);

    void delete(Long id);

    SubscriberResponse changeTariff(Long subscriberId, Long tariffId);
}
