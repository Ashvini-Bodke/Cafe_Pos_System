package com.pos.app.service;


import java.time.LocalDate;
import java.util.List;

import com.pos.app.dto.OrderRequest;
import com.pos.app.dto.OrderResponse;
import com.pos.app.dto.PaymentVerificationRequest;

public interface OrderService {
    
    OrderResponse createOrder(OrderRequest request);

    void deleteOrder(String orderId);

    List<OrderResponse> getLatestOrders();
    
    OrderResponse verifyPayment(PaymentVerificationRequest request);


   Double sumSalesByDate( LocalDate date);
   Long countByOrderDate(LocalDate date);
   List<OrderResponse> findRecentOrders();

}
