package psi.assignment.core.application;

import org.springframework.stereotype.Service;
import psi.assignment.core.domain.model.Order;
import psi.assignment.core.domain.service.OrderPricingService;
import psi.assignment.ports.inbound.PlaceOrderCommand;
import psi.assignment.ports.inbound.PlaceOrderUseCase;
import psi.assignment.ports.outbound.OrderRepository;

@Service
public class PlaceOrderService implements PlaceOrderUseCase {
    private final OrderRepository orderRepository;
    private final OrderPricingService orderPricingService;

    public PlaceOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
        this.orderPricingService = new OrderPricingService(); // Độc lập, khởi tạo trực tiếp
    }

    @Override
    public Order placeOrder(PlaceOrderCommand command) {
        Order order = new Order(command.getCustomerId(), command.getItems());

        Double total = orderPricingService.calculateTotal(order);
        order.setTotal(total);

        return orderRepository.save(order);
    }
}
