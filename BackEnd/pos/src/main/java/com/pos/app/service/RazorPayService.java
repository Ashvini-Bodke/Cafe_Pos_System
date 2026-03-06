package com.pos.app.service;

import com.pos.app.dto.RazorPayOrderResponse;
import com.razorpay.RazorpayException;

public interface RazorPayService {
    
   RazorPayOrderResponse createOrder(Double amount,String currency) throws RazorpayException;
}
