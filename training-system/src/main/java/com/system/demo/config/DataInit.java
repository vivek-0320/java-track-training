package com.system.demo.config;


import com.system.demo.model.AppUser;
import com.system.demo.model.Role;
import com.system.demo.repository.RoleRepository;
import com.system.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class DataInit {

    @Bean
    public CommandLineRunner initData(UserRepository userRepo, RoleRepository roleRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = roleRepo.findByName("ADMIN").orElseGet(() -> roleRepo.save(new Role(null,"ADMIN")));
            Role consultantRole = roleRepo.findByName("CONSULTANT").orElseGet(() -> roleRepo.save(new Role(null,"CONSULTANT")));
            Role studentRole = roleRepo.findByName("STUDENT").orElseGet(() -> roleRepo.save(new Role(null,"STUDENT")));

            if(userRepo.findByUsername("admin").isEmpty()) {
                AppUser admin = new AppUser(null,"admin",passwordEncoder.encode("admin123"),true,new HashSet<>(Set.of(adminRole)));
                userRepo.save(admin);
            }
            if(userRepo.findByUsername("consultant").isEmpty()) {
                AppUser consultant = new AppUser(null,"consultant",passwordEncoder.encode("consultant123"),true,new HashSet<>(Set.of(consultantRole)));
                userRepo.save(consultant);
            }
            if(userRepo.findByUsername("student").isEmpty()) {
                AppUser student = new AppUser(null,"student",passwordEncoder.encode("student123"),true,new HashSet<>(Set.of(studentRole)));
                userRepo.save(student);
            }
            System.out.println("Records Created");
        };
    }
}
