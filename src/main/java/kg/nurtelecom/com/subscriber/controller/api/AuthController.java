package kg.nurtelecom.com.subscriber.controller.api;

import jakarta.validation.Valid;
import kg.nurtelecom.com.subscriber.payload.request.LoginRequest;
import kg.nurtelecom.com.subscriber.payload.response.AuthResponse;
import kg.nurtelecom.com.subscriber.payload.response.CurrentUserResponse;
import kg.nurtelecom.com.subscriber.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }


    @GetMapping("/me")
    public ResponseEntity<CurrentUserResponse> me(Authentication authentication) {
        String username = authentication.getName();
        String role = authentication.getAuthorities()
                .stream()
                .findFirst()
                .map(grantedAuthority -> grantedAuthority.getAuthority())
                .orElse("ROLE_USER");

        return ResponseEntity.ok(new CurrentUserResponse(username, role));
    }
}