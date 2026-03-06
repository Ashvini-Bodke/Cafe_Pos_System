package com.pos.app.service;


import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.pos.app.dto.OrderRequest;
import com.pos.app.dto.OrderResponse;
import com.pos.app.dto.PaymentDetails;
import com.pos.app.dto.PaymentMethod;
import com.pos.app.dto.PaymentVerificationRequest;
import com.pos.app.model.Order;
import com.pos.app.model.OrderItem;
import com.pos.app.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    
    @Override
  public  OrderResponse createOrder(OrderRequest request){
    
       Order newOrder =   convertToOrderEntity(request);

       PaymentDetails paymentDetails  = new PaymentDetails();
       paymentDetails.setStatus(newOrder.getPaymentMethod() == PaymentMethod.CASH
    ? PaymentDetails.PaymentStatus.COMPLETED : PaymentDetails.PaymentStatus.PENDING);
     newOrder.setPaymentDetails(paymentDetails);

    List<OrderItem> orderItems =  request.getCartItems().stream()
     .map(this::convertToOrderItemEntity)
     .collect(Collectors.toList());

     newOrder.setItems(orderItems);
     
    newOrder =  orderRepository.save(newOrder);
   return  convertToResponse(newOrder);
     

  }

  private Order convertToOrderEntity(OrderRequest request){
   return Order.builder()
   .customerName(request.getCustomerName())
   .phoneNumber(request.getPhoneNumber())
   .subtotal(request.getSubtotal())
   .tax(request.getTax())
   .grandTotal(request.getGrandTotal())
   .paymentMethod(PaymentMethod.valueOf(request.getPaymentMethod()))
    .build();
   

  }


  private OrderResponse convertToResponse(Order newOrder){

    return OrderResponse.builder()
    .orderId(newOrder.getOrderId())
    .customerName(newOrder.getCustomerName())
    .phoneNumber(newOrder.getPhoneNumber())
    .subtotal(newOrder.getSubtotal())
    .tax(newOrder.getTax())
    .grandTotal(newOrder.getGrandTotal())
    .paymentMethod(newOrder.getPaymentMethod())
    .items(newOrder.getItems().stream().
    map(this::convertToItemResponse)
    .collect(Collectors.toList()))
    .paymentDetails(newOrder.getPaymentDetails())
    .createdAt(newOrder.getCreatedAt())
    .build();

  }


private OrderItem convertToOrderItemEntity(OrderRequest.OrderItemRequest orderItemRequest){
   return  OrderItem.builder()
    .itemId(orderItemRequest.getItemId())
    .name(orderItemRequest.getName())
    .price(orderItemRequest.getPrice())
    .quantity(orderItemRequest.getQuantity())
    .build();


    
}


private OrderResponse.OrderItemResponse convertToItemResponse(OrderItem orderItem){
   return  OrderResponse.OrderItemResponse.builder()
    .itemId(orderItem.getItemId())
    .name(orderItem.getName())
    .price(orderItem.getPrice())
    .quantity(orderItem.getQuantity())
    .build();
    

}

  @Override
public void deleteOrder(String orderId) {
    Order existingOrder = orderRepository.findByorderId(orderId)
        .orElseThrow(() -> new RuntimeException("Order not found"));

    orderRepository.delete(existingOrder);
}


  @Override
public List<OrderResponse> getLatestOrders(){

  return orderRepository.findAllByOrderByCreatedAtDesc().stream()
    .map(this::convertToResponse)
    .collect(Collectors.toList());

}

@Override
public OrderResponse verifyPayment(PaymentVerificationRequest request){

 Order existingOrder =  orderRepository.findByorderId(request.getOrderId())
  .orElseThrow(()->new RuntimeException("Order not found"));

  if(!verifyRazorpaySignature(request.getRazorpayOrderId(),
request.getRazorpayPaymentId(),request.getRazorpaySignature())){

  throw new RuntimeException("payment verification failed...");

}

PaymentDetails paymentDetails = existingOrder.getPaymentDetails();
paymentDetails.setRazorpayorderId(request.getRazorpayOrderId());
paymentDetails.setRazorpayPaymentId(request.getRazorpayPaymentId());
paymentDetails.setRazorpaySignature(request.getRazorpaySignature());

paymentDetails.setStatus(PaymentDetails.PaymentStatus.COMPLETED);

existingOrder = orderRepository.save(existingOrder);
return convertToResponse(existingOrder);


   
}

@Override
public Double sumSalesByDate( LocalDate date){
return orderRepository.sumSalesByDate(date);

 }

 @Override
  public Long countByOrderDate(LocalDate date){
   return orderRepository.countByOrderDate(date);
  }

  @Override
public List<OrderResponse> findRecentOrders() {
    return orderRepository.findRecentOrders(PageRequest.of(0, 5))
    .stream()
    .map(order -> convertToResponse(order))
    .collect(Collectors.toList());
}


private boolean verifyRazorpaySignature(String razorpayOrderId,String razorpayPaymentId,String razorpaySignature){
  return true;

}
}
