package psi.assignment.domain.service;

import psi.assignment.domain.model.Order;

public class OrderPricingService {
    public Double calculateTotal(Order order) {
        return order.getItems().stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
    }
}
