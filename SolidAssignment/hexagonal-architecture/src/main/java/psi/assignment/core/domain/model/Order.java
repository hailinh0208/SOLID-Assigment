package psi.assignment.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Long id;
    private Long customerId;
    private List<OrderItem> items;
    private Double total;

    public Order(Long customerId, List<OrderItem> items) {
        this.customerId = customerId;
        this.items = items;
    }
}