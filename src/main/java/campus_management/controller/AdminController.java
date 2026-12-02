package campus_management.controller;

import campus_management.dto.AdminLoginRequest;
import campus_management.entity.Admin;
import campus_management.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AdminLoginRequest request) {

        Optional<Admin> adminOptional =
                adminService.findByUsername(request.getUsername());

        if (adminOptional.isEmpty()) {
            return ResponseEntity.status(401)
                    .body(Map.of("message", "Invalid username or password"));
        }

        Admin admin = adminOptional.get();

        if (!passwordEncoder.matches(
                request.getPassword(), admin.getPassword())) {

            return ResponseEntity.status(401)
                    .body(Map.of("message", "Invalid username or password"));
        }

        return ResponseEntity.ok(
                Map.of(
                        "id", admin.getId(),
                        "username", admin.getUsername(),
                        "message", "Admin login successful"
                )
        );
    }
}