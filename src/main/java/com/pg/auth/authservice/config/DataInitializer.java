package com.pg.auth.authservice.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pg.auth.authservice.entity.Role;
import com.pg.auth.authservice.repository.RoleRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initRoles(RoleRepository roleRepository) {
        return args -> {

            if (roleRepository.findByName("MANAGER").isEmpty()) {
                Role manager = new Role();
                manager.setName("MANAGER");
                roleRepository.save(manager);
            }

            if (roleRepository.findByName("TENANT").isEmpty()) {
                Role tenant = new Role();
                tenant.setName("TENANT");
                roleRepository.save(tenant);
            }
        };
    }
}
