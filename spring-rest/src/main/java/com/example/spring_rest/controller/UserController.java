package com.example.spring_rest.controller;

import com.example.spring_rest.entity.User;
import com.example.spring_rest.dto.LoginRequest;
import com.example.spring_rest.dto.PasswordUpdateRequest;
import com.example.spring_rest.dto.UserUpdateRequest;
import com.example.spring_rest.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/users")
@Validated
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Register a new user",
    description = "Create a new user")
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
        User savedUser = userService.addUser(user);
        if (savedUser == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already taken");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        return userService.login(request.name(), request.password()) != null ?
                ResponseEntity.ok("Login Successful ! ") :
                ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials !");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> searchById(@PathVariable @Positive(message = "User ID must be greater than zero") int id) {
        User user = userService.getById(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User does not exist !");
        }
        return ResponseEntity.ok(user);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable @Positive(message = "User ID must be greater than zero") int id) {
        userService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User deleted successfully !");
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateUser(@Valid @RequestBody UserUpdateRequest request) {
        User user = new User(request.id(), request.email(), request.name(), request.password());
        User newUser = userService.updateUser(user.getId(), user);
        return newUser != null ?
                ResponseEntity.status(HttpStatus.CREATED).body(newUser) :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found !");
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<?> searchByName(@PathVariable @NotBlank(message = "Name is required") String name) {
        User user = userService.findByName(name);
        return user != null ?
                ResponseEntity.ok(user) :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("User does not exist");
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> searchByEmail(
            @PathVariable @NotBlank(message = "Email is required")
            @Email(message = "Email must be valid") String email) {
        User user = userService.findByEmail(email);
        return user != null ?
                ResponseEntity.ok(user) :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("User does not exist");
    }

    @PatchMapping("/{id}/password")
    public ResponseEntity<?> updatePassword(
            @PathVariable @Positive(message = "User ID must be greater than zero") int id,
            @Valid @RequestBody PasswordUpdateRequest request) {
        User user = userService.updatePassword(id, request.password());
        return user != null ?
                ResponseEntity.ok(user) :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("User does not exist");
    }

    @GetMapping("/count")
    public ResponseEntity<?> getUsersCount() {
        return ResponseEntity.ok("Total Registered Users : " + userService.getUsersCount());
    }

    @GetMapping("/sorted")
    public ResponseEntity<?> getUsersSorted() {
        List<User> users = userService.getAllUsersSorted();
        StringBuilder result = new StringBuilder(String.format("%-5s | %-15s | %-25s ", "ID", "Name", "Email"));
        for (User u : users) {
            result.append("\n").append(String.format("%-5s | %-15s | %-25s ", u.getId(), u.getName(), u.getEmail()));
        }
        return ResponseEntity.ok(result.toString());
    }
}
