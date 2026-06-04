package psi.assignment.ports.inbound;

import psi.assignment.core.domain.model.Order;

public interface PlaceOrderUseCase {
    Order placeOrder(PlaceOrderCommand command);
}
