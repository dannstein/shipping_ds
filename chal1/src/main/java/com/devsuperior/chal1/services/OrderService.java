package com.devsuperior.chal1.services;

import com.devsuperior.chal1.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ShippingService shippingService;

    public double total(Order order){
        double orderValue = order.getBasic();

        return orderValue - (orderValue * (order.getDiscount()/100)) + shippingService.shipment(order);
    }
}
