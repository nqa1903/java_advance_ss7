package solidorder.payment;

public class CreditCardPayment implements PaymentMethod {

    public boolean process(double amount){

        System.out.println("Xử lý thanh toán qua thẻ tín dụng: "+(int)amount+" - Thành công!");

        return true;
    }
}