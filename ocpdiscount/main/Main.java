package ocpdiscount.main;

import ocpdiscount.service.OrderCalculator;
import ocpdiscount.strategy.*;

public class Main {

    public static void main(String[] args) {

        double total = 1000000;

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng PercentageDiscount 10%");

        OrderCalculator calculator1 =
                new OrderCalculator(new PercentageDiscount(10));

        System.out.println("Số tiền sau giảm: " +
                (int)calculator1.calculate(total));


        System.out.println();

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng FixedDiscount 50.000");

        OrderCalculator calculator2 =
                new OrderCalculator(new FixedDiscount(50000));

        System.out.println("Số tiền sau giảm: " +
                (int)calculator2.calculate(total));


        System.out.println();

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng NoDiscount");

        OrderCalculator calculator3 =
                new OrderCalculator(new NoDiscount());

        System.out.println("Số tiền sau giảm: " +
                (int)calculator3.calculate(total));


        System.out.println();

        System.out.println("Thêm HolidayDiscount 15% (không sửa code cũ)");

        OrderCalculator calculator4 =
                new OrderCalculator(new HolidayDiscount());

        System.out.println("Số tiền sau giảm: " +
                (int)calculator4.calculate(total));

    }
}