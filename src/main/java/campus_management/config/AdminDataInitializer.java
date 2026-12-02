package campus_management.config;

import campus_management.entity.Admin;
import campus_management.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class AdminDataInitializer {

    @Bean
    CommandLineRunner createAdmin(AdminRepository adminRepository) {

        return args -> {

            if (adminRepository.findByUsername("admin").isEmpty()) {

                BCryptPasswordEncoder encoder =
                        new BCryptPasswordEncoder();

                Admin admin = new Admin();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("Admin@123"));

                adminRepository.save(admin);

                System.out.println("Default admin account created!");
            }
        };
    }
}