package kg.nurtelecom.com.subscriber.controller.api;

import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;
import kg.nurtelecom.com.subscriber.service.ManagerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager")
public class ManagerController {

    private final ManagerService managerService;

    public ManagerController(ManagerService managerService) {
        this.managerService = managerService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<SubscriberResponse>> getAllUsers() {
        return ResponseEntity.ok(managerService.getAllUsers());
    }

    @GetMapping("/tariffs")
    public ResponseEntity<List<TariffResponse>> getAllTariffs() {
        return ResponseEntity.ok(managerService.getAllTariffs());
    }
}