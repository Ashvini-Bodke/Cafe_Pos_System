package com.pos.app.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.pos.app.dto.OrderResponse;
import com.pos.app.dto.PaymentRequest;
import com.pos.app.dto.PaymentVerificationRequest;
import com.pos.app.dto.RazorPayOrderResponse;
import com.pos.app.service.OrderService;
import com.pos.app.service.RazorPayService;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {
    
private final RazorPayService razorPayService;
private final OrderService orderService;


@PostMapping("/create-order")
@ResponseStatus(HttpStatus.CREATED)
public RazorPayOrderResponse createRazorpayOrder(@RequestBody PaymentRequest request) throws RazorpayException{
 return  razorPayService.createOrder(request.getAmount(), request.getCurrency());

}

 @PostMapping("/verify")
    public OrderResponse verifyPayment(@RequestBody PaymentVerificationRequest request){
      return   orderService.verifyPayment(request);
    }


}
