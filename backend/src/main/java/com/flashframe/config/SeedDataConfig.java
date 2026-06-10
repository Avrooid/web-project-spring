package com.flashframe.config;

import com.flashframe.entity.Role;
import com.flashframe.entity.RoleName;
import com.flashframe.entity.User;
import com.flashframe.repository.RoleRepository;
import com.flashframe.repository.UserRepository;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class SeedDataConfig {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seedUsers() {
        return args -> {
            Role userRole = roleRepository.findByName(RoleName.USER)
                    .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.USER).build()));

            Role adminRole = roleRepository.findByName(RoleName.ADMIN)
                    .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ADMIN).build()));

            if (!userRepository.existsByEmailIgnoreCase("admin@flashframe.local")) {
                userRepository.save(User.builder()
                        .name("FlashFrame Admin")
                        .email("admin@flashframe.local")
                        .phone("+7 (900) 000-00-01")
                        .password(passwordEncoder.encode("Admin123!"))
                        .roles(Set.of(adminRole, userRole))
                        .build());
            }

            if (!userRepository.existsByEmailIgnoreCase("user@flashframe.local")) {
                userRepository.save(User.builder()
                        .name("Demo User")
                        .email("user@flashframe.local")
                        .phone("+7 (900) 000-00-02")
                        .password(passwordEncoder.encode("User123!"))
                        .roles(Set.of(userRole))
                        .build());
            }
        };
    }
}
