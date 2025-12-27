package com.example.bk.web;

import com.example.bk.dtos.DashboardDTO;
import com.example.bk.services.BanqueService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class DashboardController {

    private final BanqueService banqueService;

    @GetMapping("/dashboard/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public DashboardDTO getDashboardStats() {
        return banqueService.getDashboardStats();
    }
}