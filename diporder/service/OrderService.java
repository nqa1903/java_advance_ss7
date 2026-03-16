package diporder.service;

import diporder.model.Order;
import diporder.repository.OrderRepository;
import diporder.notification.NotificationService;

public class OrderService {

    private OrderRepository repository;
    private NotificationService notificationService;

    public OrderService(OrderRepository repository,
                        NotificationService notificationService) {

        this.repository = repository;
        this.notificationService = notificationService;
    }

    public void createOrder(Order order) {

        repository.save(order);

        notificationService.send(
                "Đơn hàng " + order.getOrderId() + " đã được tạo",
                "customer"
        );
    }
}