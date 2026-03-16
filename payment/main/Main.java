package payment.main;

import payment.implementation.*;
import payment.service.PaymentProcessor;

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        System.out.println("COD");

        processor.processPayment(
                new CODPayment(),
                500000
        );

        System.out.println();


        System.out.println("Thẻ tín dụng");

        processor.processPayment(
                new CreditCardPayment(),
                1000000
        );

        System.out.println();


        System.out.println("Ví MoMo");

        processor.processPayment(
                new MomoPayment(),
                750000
        );

        System.out.println();


        System.out.println("Kiểm tra LSP");

        processor.processPayment(
                new MomoPayment(),
                1000000
        );

    }
}