package com.technova.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class RevenueResponse {
    private String period;
    private Long totalOrders;
    private BigDecimal totalRevenue;
}
