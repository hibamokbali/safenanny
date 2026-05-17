package com.PI.safenanny.Controllers;

import com.PI.safenanny.Entities.Admin;
import com.PI.safenanny.Repositories.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired

    private AdminRepository adminRepository;

    @GetMapping
    public List<Admin> findAll() {
        return adminRepository.findAll();
    }}