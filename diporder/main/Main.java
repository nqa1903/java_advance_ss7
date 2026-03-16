package diporder.main;

import diporder.model.Order;
import diporder.repository.*;
import diporder.notification.*;
import diporder.service.OrderService;

public class Main {

    public static void main(String[] args) {

        System.out.println("Dùng FileOrderRepository và EmailService");

        OrderService service1 =
                new OrderService(
                        new FileOrderRepository(),
                        new EmailService()
                );

        service1.createOrder(new Order("ORD001"));

        System.out.println();

        System.out.println("Đổi sang DatabaseOrderRepository và SMSNotification");

        OrderService service2 =
                new OrderService(
                        new DatabaseOrderRepository(),
                        new SMSNotification()
                );

        service2.createOrder(new Order("ORD002"));

    }
}