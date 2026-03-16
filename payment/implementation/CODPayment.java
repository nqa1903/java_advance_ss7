package payment.implementation;

import payment.interfaces.CODPayable;

public class CODPayment implements CODPayable {

    @Override
    public void processCOD(double amount) {

        System.out.println("Xử lý thanh toán COD: "
                + (int) amount + " - Thành công");
    }
}