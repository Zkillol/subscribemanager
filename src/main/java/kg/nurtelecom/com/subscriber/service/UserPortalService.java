package kg.nurtelecom.com.subscriber.service;

import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserPortalService {

    SubscriberResponse getMyProfile(String username);

    List<TariffResponse> getAllTariffs();

    SubscriberResponse changeMyTariff(String username, Long tariffId);

    SubscriberResponse uploadMyPhoto(String username, MultipartFile file);
}