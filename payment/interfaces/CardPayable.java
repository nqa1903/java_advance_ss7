package payment.interfaces;

public interface CardPayable extends PaymentMethod {

    void processCreditCard(double amount);

}