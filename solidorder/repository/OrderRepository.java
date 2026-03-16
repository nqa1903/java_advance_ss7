package solidorder.repository;

import solidorder.model.Order;

public interface OrderRepository {

    void save(Order order);

}