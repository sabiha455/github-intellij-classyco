package com.classyco.ims.controller;

import com.classyco.ims.entity.Admin;
import com.classyco.ims.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/save")
    public Admin saveAdmin(@RequestBody Admin admin) {
        return adminService.saveAdmin(admin);
    }

    @GetMapping("/{username}")
    public Optional<Admin> getAdminByUsername(@PathVariable String username) {
        return adminService.findByUsername(username);
    }
}