package kg.nurtelecom.com.subscriber.controller.api;

import jakarta.validation.Valid;
import kg.nurtelecom.com.subscriber.payload.request.CreateTariffRequest;
import kg.nurtelecom.com.subscriber.payload.request.UpdateTariffRequest;
import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;
import kg.nurtelecom.com.subscriber.service.AdminService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<SubscriberResponse>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @GetMapping("/tariffs")
    public ResponseEntity<List<TariffResponse>> getAllTariffs() {
        return ResponseEntity.ok(adminService.getAllTariffs());
    }

    @PostMapping("/tariffs")
    public ResponseEntity<TariffResponse> createTariff(@Valid @RequestBody CreateTariffRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.createTariff(request));
    }

    @PutMapping("/tariffs/{id}")
    public ResponseEntity<TariffResponse> updateTariff(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTariffRequest request
    ) {
        return ResponseEntity.ok(adminService.updateTariff(id, request));
    }
}