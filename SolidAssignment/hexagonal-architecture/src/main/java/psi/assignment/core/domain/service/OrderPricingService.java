package psi.assignment.core.domain.service;

import psi.assignment.core.domain.model.Order;

public class OrderPricingService {
    public Double calculateTotal(Order order) {
        return order.getItems().stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
    }
}
