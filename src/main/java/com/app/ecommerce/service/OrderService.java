package com.app.ecommerce.service;

import java.util.List;
import com.app.ecommerce.dto.OrderRequest;
import com.app.ecommerce.entity.Order;

public interface OrderService {

    Order placeOrder(OrderRequest request);

    List<Order> getOrdersByUser(Long userId);
}
