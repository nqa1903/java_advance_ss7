package ordermanagement.repository;

import ordermanagement.model.Order;

public class OrderRepository {

    public void save(Order order) {
        System.out.println("Đã lưu đơn hàng " + order.getOrderId());
    }
}