package diporder.repository;

import diporder.model.Order;
import java.util.List;

public interface OrderRepository {

    void save(Order order);

    List<Order> findAll();
}