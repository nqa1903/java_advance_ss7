package solidorder.payment;

public interface PaymentMethod {

    boolean process(double amount);

}