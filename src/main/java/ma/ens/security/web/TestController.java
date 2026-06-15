package ma.ens.security.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/api/user/profile")
    public Map<String, String> userProfile(Authentication authentication) {
        return Map.of(
            "message", "Accès autorisé",
            "username", authentication.getName(),
            "role", "USER"
        );
    }

    @GetMapping("/api/admin/dashboard")
    public Map<String, String> adminDashboard(Authentication authentication) {
        return Map.of(
            "message", "Tableau de bord Admin",
            "username", authentication.getName(),
            "role", "ADMIN"
        );
    }
}