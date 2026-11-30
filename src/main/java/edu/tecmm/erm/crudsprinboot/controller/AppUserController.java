package edu.tecmm.erm.crudsprinboot.controller;

import edu.tecmm.erm.crudsprinboot.model.AppUser;
import edu.tecmm.erm.crudsprinboot.services.AppUserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v0/users")
public class AppUserController {

    private final AppUserService appUserService;

    public AppUserController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @PostMapping("/register")
    public AppUser register(@RequestBody AppUser user) {
        return appUserService.createUser(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    public List<AppUser> getAllUsers() {
        return appUserService.getAllUsers();
    }
}