package solidorder.main;

import java.util.Scanner;

import solidorder.model.*;
import solidorder.discount.*;
import solidorder.payment.*;
import solidorder.notification.*;
import solidorder.repository.*;
import solidorder.service.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        while(true){

            System.out.println("\n===== HỆ THỐNG ĐƠN HÀNG =====");
            System.out.println("1. Tạo đơn hàng mới");
            System.out.println("0. Thoát");

            int choice=sc.nextInt();
            sc.nextLine();

            if(choice==0) break;

            System.out.print("Nhập tên khách hàng: ");
            String name=sc.nextLine();

            System.out.print("Nhập email: ");
            String email=sc.nextLine();

            Customer customer=new Customer(name,email);

            System.out.print("Nhập tổng tiền đơn hàng: ");
            double total=sc.nextDouble();

            System.out.println("Chọn loại giảm giá:");
            System.out.println("1. Giảm 10%");
            System.out.println("2. Giảm 50000");
            System.out.println("3. Không giảm");

            int d=sc.nextInt();

            DiscountStrategy discount;

            if(d==1)
                discount=new PercentageDiscount(10);
            else if(d==2)
                discount=new FixedDiscount(50000);
            else
                discount=new NoDiscount();


            System.out.println("Chọn phương thức thanh toán:");
            System.out.println("1. COD");
            System.out.println("2. Thẻ tín dụng");
            System.out.println("3. MoMo");

            int p=sc.nextInt();

            PaymentMethod payment;

            if(p==1)
                payment=new CODPayment();
            else if(p==2)
                payment=new CreditCardPayment();
            else
                payment=new MomoPayment();


            Order order=new Order(customer,total);

            OrderService service=new OrderService(
                    discount,
                    payment,
                    new EmailService(),
                    new FileOrderRepository()
            );

            service.processOrder(order);

        }
    }
}