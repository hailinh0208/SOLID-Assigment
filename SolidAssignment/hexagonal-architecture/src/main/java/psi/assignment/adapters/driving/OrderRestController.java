package psi.assignment.adapters.driving;

import org.springframework.http.HttpStatus;
import psi.assignment.adapters.driving.dto.PlaceOrderRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import psi.assignment.core.domain.model.Order;
import psi.assignment.ports.inbound.PlaceOrderCommand;
import psi.assignment.ports.inbound.PlaceOrderUseCase;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderRestController {
    private final PlaceOrderUseCase placeOrderUseCase;

    public OrderRestController(PlaceOrderUseCase placeOrderUseCase) {
        this.placeOrderUseCase = placeOrderUseCase;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createOrder(@RequestBody PlaceOrderRequest request) {
        PlaceOrderCommand command = new PlaceOrderCommand(request.getCustomerId(), request.getItems());
        Order result = placeOrderUseCase.placeOrder(command);

        Map<String, Object> response = new HashMap<>();
        response.put("orderId", result.getId());
        response.put("total", result.getTotal());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
