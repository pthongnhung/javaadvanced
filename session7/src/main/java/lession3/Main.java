package lession3;

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        // COD
        PaymentMethod cod = new CODPayment();
        processor.processPayment(cod, 500000);

        // Thẻ tín dụng
        PaymentMethod card = new CreditCardPayment();
        processor.processPayment(card, 1000000);

        // Ví MoMo
        PaymentMethod momo = new MomoPayment();
        processor.processPayment(momo, 750000);

        // Kiểm tra LSP
        PaymentMethod test = new CreditCardPayment();
        processor.processPayment(test, 200000);

        // thay implementation
        test = new MomoPayment();
        processor.processPayment(test, 200000);

    }
}