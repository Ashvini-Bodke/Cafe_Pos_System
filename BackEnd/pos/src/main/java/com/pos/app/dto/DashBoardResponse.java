package com.pos.app.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DashBoardResponse {
    
    private Double todaysSales;
    private Long todatOrderCount;
    private List<OrderResponse> recentOrders;

}
