package com.pos.app.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pos.app.dto.DashBoardResponse;
import com.pos.app.dto.OrderResponse;
import com.pos.app.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashBoardController {

    private final OrderService orderService;

    @GetMapping
    public DashBoardResponse getdashBoardData(){
       LocalDate today = LocalDate.now();
        Double todaysSale =  orderService.sumSalesByDate(today);
       Long todayOrderCount = orderService.countByOrderDate(today);

     List<OrderResponse> recentOrders =   orderService.findRecentOrders();
     return new DashBoardResponse(
        todaysSale != null ? todaysSale : 0.0,
        todayOrderCount != null ? todayOrderCount : 0,
        recentOrders
     );
    }

    
}
