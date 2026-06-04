package psi.assignment.infrastructure.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import psi.assignment.application.ports.inbound.PlaceOrderCommand;
import psi.assignment.application.usecase.PlaceOrderUseCase;
import psi.assignment.domain.model.Order;
import psi.assignment.infrastructure.controller.dto.PlaceOrderRequest;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final PlaceOrderUseCase placeOrderUseCase;

    public OrderController(PlaceOrderUseCase placeOrderUseCase) {
        this.placeOrderUseCase = placeOrderUseCase;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> placeOrder(@RequestBody PlaceOrderRequest request) {
        PlaceOrderCommand command = new PlaceOrderCommand(request.getCustomerId(), request.getItems());

        Order savedOrder = placeOrderUseCase.placeOrder(command);

        Map<String, Object> response = new HashMap<>();
        response.put("orderId", savedOrder.getId());
        response.put("total", savedOrder.getTotal());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
