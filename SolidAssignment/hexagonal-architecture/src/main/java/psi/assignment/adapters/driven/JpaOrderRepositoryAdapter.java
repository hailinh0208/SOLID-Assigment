package psi.assignment.adapters.driven;

import org.springframework.stereotype.Repository;
import psi.assignment.core.domain.model.Order;
import psi.assignment.ports.outbound.OrderRepository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class JpaOrderRepositoryAdapter implements OrderRepository {
    private final Map<Long, Order> fakeDatabaseTable = new ConcurrentHashMap<>();
    private final AtomicLong primaryKeyGenerator = new AtomicLong(1);

    @Override
    public Order save(Order order) {
        if (order.getId() == null) {
            order.setId(primaryKeyGenerator.getAndIncrement());
        }

        fakeDatabaseTable.put(order.getId(), order);
        System.out.println("[MOCK DB] Đã chạy luồng lưu trữ vào bộ nhớ in-memory thành công cho Order ID: " + order.getId());

        return order;
    }
}
