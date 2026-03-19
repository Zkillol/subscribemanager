package kg.nurtelecom.com.subscriber.controller.spring_mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboardPage() {
        return "dashboard";
    }

    @GetMapping("/admin/users")
    public String adminUsersPage() {
        return "admin-users";
    }

    @GetMapping("/admin/tariffs")
    public String adminTariffsPage() {
        return "admin-tariffs";
    }

    @GetMapping("/manager/users")
    public String managerUsersPage() {
        return "manager-users";
    }

    @GetMapping("/manager/tariffs")
    public String managerTariffsPage() {
        return "manager-tariffs";
    }

    @GetMapping("/user/profile")
    public String userProfilePage() {
        return "user-profile";
    }

    @GetMapping("/user/tariffs")
    public String userTariffsPage() {
        return "user-tariffs";
    }
}