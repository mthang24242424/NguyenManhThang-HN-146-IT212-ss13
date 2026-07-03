package com.technova.controller;

import com.technova.dto.RevenueResponse;
import com.technova.service.RevenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/admin/revenue")
@RequiredArgsConstructor
@PreAuthorize("hasRole('MANAGER')")
public class RevenueController {

    private final RevenueService revenueService;

    @GetMapping("/daily")
    public ResponseEntity<RevenueResponse> getDailyRevenue(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(revenueService.getDailyRevenue(date));
    }

    @GetMapping("/monthly")
    public ResponseEntity<RevenueResponse> getMonthlyRevenue(
            @RequestParam int year,
            @RequestParam int month) {
        return ResponseEntity.ok(revenueService.getMonthlyRevenue(year, month));
    }
}
