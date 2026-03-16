package solidorder.service;

import solidorder.discount.DiscountStrategy;
import solidorder.payment.PaymentMethod;
import solidorder.notification.NotificationService;
import solidorder.repository.OrderRepository;
import solidorder.model.Order;

public class OrderService {

    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;
    private OrderRepository repository;

    public OrderService(
            DiscountStrategy discount,
            PaymentMethod payment,
            NotificationService notification,
            OrderRepository repository){

        this.discount=discount;
        this.payment=payment;
        this.notification=notification;
        this.repository=repository;
    }

    public void processOrder(Order order){

        double total=order.getTotalAmount();

        double afterDiscount=discount.applyDiscount(total);

        System.out.println("Tổng tiền: "+(int)total);
        System.out.println("Sau giảm giá: "+(int)afterDiscount);

        if(payment.process(afterDiscount)){

            repository.save(order);

            notification.send(
                    "Đơn hàng của bạn đã được xác nhận.",
                    order.getCustomer().getEmail()
            );
        }
    }
}