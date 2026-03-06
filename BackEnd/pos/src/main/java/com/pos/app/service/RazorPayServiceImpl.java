package com.pos.app.service;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.pos.app.dto.RazorPayOrderResponse;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RazorPayServiceImpl implements RazorPayService {

    @Value("${razorpay.key.id}")
    private String razorpaykeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    @Override
    public RazorPayOrderResponse createOrder(Double amount, String currency)
            throws RazorpayException {

        RazorpayClient razorpayClient =
                new RazorpayClient(razorpaykeyId, razorpayKeySecret);

        int amountInPaise = (int) (amount * 100);

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amountInPaise);
        orderRequest.put("currency", currency);
        orderRequest.put("receipt", "order_rcptid_" + System.currentTimeMillis());
        orderRequest.put("payment_capture", 1);

        Order razorpayOrder =
                razorpayClient.orders.create(orderRequest);

        return convertToResponse(razorpayOrder);
    }

    private RazorPayOrderResponse convertToResponse(Order order) {

        return RazorPayOrderResponse.builder()
                .id(order.get("id"))
                .entity(order.get("entity"))
                .amount(order.get("amount"))
                .currency(order.get("currency"))
                .satus(order.get("status"))
                .created_at(order.get("created_at"))
                .receipt(order.get("receipt"))
                .build();
    }

   
}
