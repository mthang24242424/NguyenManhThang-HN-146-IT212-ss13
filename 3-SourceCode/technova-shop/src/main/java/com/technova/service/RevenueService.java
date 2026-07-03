package com.technova.service;

import com.technova.dto.RevenueResponse;
import com.technova.model.Order;
import com.technova.model.OrderStatus;
import com.technova.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RevenueService {

    private final OrderRepository orderRepository;

    public RevenueResponse getDailyRevenue(LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(LocalTime.MAX);

        List<Order> orders = orderRepository.findByOrderDateBetween(start, end);
        List<Order> completedOrders = filterCompletedOrders(orders);

        BigDecimal totalRevenue = completedOrders.stream()
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return RevenueResponse.builder()
                .period("Daily: " + date.toString())
                .totalOrders((long) completedOrders.size())
                .totalRevenue(totalRevenue)
                .build();
    }

    public RevenueResponse getMonthlyRevenue(int year, int month) {
        LocalDateTime start = LocalDateTime.of(year, month, 1, 0, 0);
        LocalDateTime end = start.plusMonths(1).minusSeconds(1);

        List<Order> orders = orderRepository.findByOrderDateBetween(start, end);
        List<Order> completedOrders = filterCompletedOrders(orders);

        BigDecimal totalRevenue = completedOrders.stream()
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return RevenueResponse.builder()
                .period(String.format("Monthly: %d-%02d", year, month))
                .totalOrders((long) completedOrders.size())
                .totalRevenue(totalRevenue)
                .build();
    }

    private List<Order> filterCompletedOrders(List<Order> orders) {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .toList();
    }
}
