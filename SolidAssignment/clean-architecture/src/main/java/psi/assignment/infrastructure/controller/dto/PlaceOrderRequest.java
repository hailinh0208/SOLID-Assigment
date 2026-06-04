package psi.assignment.infrastructure.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import psi.assignment.domain.model.OrderItem;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PlaceOrderRequest {
    private Long customerId;
    private List<OrderItem> items;
}
