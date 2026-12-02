
package campus_management.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // Allow browser preflight requests
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // Public login and registration APIs
                        .requestMatchers(
                                "/api/students/register",
                                "/api/students/login",
                                "/api/admin/login"
                        ).permitAll()

                        // Resource access
                        .requestMatchers(
                                HttpMethod.GET, "/api/resources/**"
                        ).hasAnyRole("STUDENT", "ADMIN")

                        .requestMatchers(
                                "/api/resources/**"
                        ).hasRole("ADMIN")

                        // Booking access
                        .requestMatchers(HttpMethod.POST, "/api/bookings")
                        .hasRole("STUDENT")

                        .requestMatchers(HttpMethod.GET, "/api/bookings/my-bookings")
                        .hasRole("STUDENT")

                        .requestMatchers("/api/bookings/**")
                        .hasRole("ADMIN")

                        // Issue access
                        .requestMatchers(HttpMethod.POST, "/api/issues")
                        .hasRole("STUDENT")

                        .requestMatchers(HttpMethod.GET, "/api/issues/my-issues")
                        .hasRole("STUDENT")

                        .requestMatchers("/api/issues/**")
                        .hasRole("ADMIN")

                        // Only admin can view all students
                        .requestMatchers("/api/students/**")
                        .hasRole("ADMIN")

                        // All other APIs require authentication
                        .anyRequest().authenticated()
                )

                // HTTP Basic authentication
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
