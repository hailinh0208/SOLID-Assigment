package psi.assignment.application.ports.inbound;

import lombok.Getter;
import lombok.Setter;
import psi.assignment.domain.model.OrderItem;

import java.util.List;

@Getter
@Setter
public class PlaceOrderCommand {
    private final Long customerId;
    private final List<OrderItem> items;

    public PlaceOrderCommand(Long customerId, List<OrderItem> items) {
        this.customerId = customerId;
        this.items = items;
    }
}
