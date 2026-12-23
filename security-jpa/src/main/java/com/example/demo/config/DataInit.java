package com.example.demo.config;

import com.example.demo.model.AppUser;
import com.example.demo.model.Role;
import com.example.demo.repository.RoleRepo;
import com.example.demo.repository.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class DataInit {

    @Bean
    public CommandLineRunner initData(UserRepo userRepo, RoleRepo roleRepo, PasswordEncoder encoder, PasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = roleRepo.findByName("ADMIN").orElseGet(() -> roleRepo.save(new Role(null,"ADMIN")));
            Role studentRole = roleRepo.findByName("STUDENT").orElseGet(() -> roleRepo.save(new Role(null,"STUDENT")));

            if(userRepo.findByUsername("admin").isEmpty()) {
                AppUser admin = new AppUser(null,"admin",passwordEncoder.encode("admin123"),true,new HashSet<>(Set.of(adminRole)));
                userRepo.save(admin);
            }
            if(userRepo.findByUsername("student").isEmpty()) {
                AppUser student = new AppUser(null,"student",passwordEncoder.encode("student123"),true,new HashSet<>(Set.of(studentRole)));
                userRepo.save(student);
            }
            System.out.println("Records Created");
        };
    }
}
