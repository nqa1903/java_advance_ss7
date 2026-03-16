package solidorder.payment;

public class CODPayment implements PaymentMethod {

    public boolean process(double amount){

        System.out.println("Xử lý thanh toán COD: "+(int)amount+" - Thành công!");

        return true;
    }
}