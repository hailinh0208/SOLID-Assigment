package psi.assignment.ports.outbound;

import psi.assignment.core.domain.model.Order;

public interface OrderRepository {
    Order save(Order order);
}
