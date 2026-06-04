package psi.assignment.application.ports.outbound;

import psi.assignment.domain.model.Order;

public interface OrderRepository {
    Order save(Order order);
}
