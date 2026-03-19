package kg.nurtelecom.com.subscriber.controller.api;

import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;
import kg.nurtelecom.com.subscriber.service.UserPortalService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserPortalService userPortalService;

    public UserController(UserPortalService userPortalService) {
        this.userPortalService = userPortalService;
    }

    @GetMapping("/profile")
    public ResponseEntity<SubscriberResponse> getProfile(Authentication authentication) {
        return ResponseEntity.ok(userPortalService.getMyProfile(authentication.getName()));
    }

    @GetMapping("/tariffs")
    public ResponseEntity<List<TariffResponse>> getTariffs() {
        return ResponseEntity.ok(userPortalService.getAllTariffs());
    }

    @PatchMapping("/tariffs/{tariffId}")
    public ResponseEntity<SubscriberResponse> changeMyTariff(
            @PathVariable Long tariffId,
            Authentication authentication
    ) {
        return ResponseEntity.ok(userPortalService.changeMyTariff(authentication.getName(), tariffId));
    }

    @PostMapping("/photo")
    public ResponseEntity<SubscriberResponse> uploadMyPhoto(
            @RequestParam("file") MultipartFile file,
            Authentication authentication
    ) {
        return ResponseEntity.ok(userPortalService.uploadMyPhoto(authentication.getName(), file));
    }
}