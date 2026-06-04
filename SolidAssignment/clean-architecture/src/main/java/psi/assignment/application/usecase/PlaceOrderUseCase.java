package psi.assignment.application.usecase;

import psi.assignment.application.ports.inbound.PlaceOrderCommand;
import psi.assignment.domain.model.Order;

public interface PlaceOrderUseCase {
    Order placeOrder(PlaceOrderCommand command);
}
