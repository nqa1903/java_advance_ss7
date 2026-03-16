package solidorder.payment;

public class MomoPayment implements PaymentMethod {

    public boolean process(double amount){

        System.out.println("Thanh toán MoMo: "+(int)amount+" - Thành công!");

        return true;
    }
}