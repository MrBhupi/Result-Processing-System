package com.project.Project.controller;

import com.project.Project.dto.PasswordChangeRequest;
import com.project.Project.dto.UserRequest;
import com.project.Project.model.Role;
import com.project.Project.model.Users;
import com.project.Project.service.UserRegistrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UserRegistrationService registrationService;

    public UsersController(UserRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    // ================= CREATE USER =================
    @PostMapping("/create")
    public ResponseEntity<Users> createUser(@RequestBody UserRequest request) {
        Users user = registrationService.registerUser(request);
        return ResponseEntity.ok(user);
    }

    // ================= GET USERS =================
    @GetMapping
    public ResponseEntity<List<Users>> getUsers(@RequestParam(required = false) Role role) {
        List<Users> users = registrationService.getUsers(role);
        return ResponseEntity.ok(users);
    }

    // ================= DELETE USER =================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        registrationService.deleteUser(id);
        return ResponseEntity.ok("User deleted with id: " + id);
    }

    // ================= CHANGE PASSWORD =================
    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(@RequestBody PasswordChangeRequest request) {

        // Get the currently logged-in user's username from Spring Security
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        // Lookup the user by username
        Users user = registrationService.findByUsername(username);

        // Change password
        registrationService.changePassword(user.getId(), request.getNewPassword());

        return ResponseEntity.ok("Password changed successfully");
    }
}
