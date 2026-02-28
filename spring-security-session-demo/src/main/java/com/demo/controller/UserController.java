package com.demo.controller;

import com.demo.controller.request.RegisterRequest;
import com.demo.model.UserEntity;
import com.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {
    private final UserService userService;

    @PostMapping(value = "/create")
    public String createUser(@RequestBody RegisterRequest registerRequest) {
        return userService.createUser(registerRequest);
    }

    // Only ADMIN — using @PreAuthorize
    @GetMapping("/get-all")
    @PreAuthorize("hasRole('ADMIN')") // Should not have 'ROLE_' prefix
    // @PreAuthorize("hasAuthority('ROLE_ADMIN')") // Should have 'ROLE_' prefix
    public List<UserEntity> getAllUsers() {
        return userService.getAllUsers();
    }

    // User can only fetch their own data — using @PostAuthorize
    @GetMapping("/get/{id}")
    @PostAuthorize("returnObject.username == authentication.name")
    public UserEntity getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/secured")
    @Secured({"ROLE_ADMIN", "ROLE_SUPER_USER"}) // Should have 'ROLE_' prefix
    // @RolesAllowed({"ADMIN", "MANAGER"}) // Should not have 'ROLE_' prefix
    public String securedEndpoint() {
        return "This is a very secure endpoint and only few users can view it";
    }

}
