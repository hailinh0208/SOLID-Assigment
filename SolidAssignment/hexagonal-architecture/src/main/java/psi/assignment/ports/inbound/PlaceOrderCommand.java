package psi.assignment.ports.inbound;

import lombok.Getter;
import lombok.Setter;
import psi.assignment.core.domain.model.OrderItem;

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
