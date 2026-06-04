package psi.assignment.application.ports.inbound;

import org.springframework.stereotype.Service;
import psi.assignment.application.ports.outbound.OrderRepository;
import psi.assignment.application.usecase.PlaceOrderUseCase;
import psi.assignment.domain.model.Order;
import psi.assignment.domain.service.OrderPricingService;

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
