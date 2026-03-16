package lession2;

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        // COD
        PaymentMethod cod = new CODPayment();
        processor.processPayment(cod, 500000);

        // Credit Card
        PaymentMethod card = new CreditCardPayment();
        processor.processPayment(card, 1000000);

        // Momo
        PaymentMethod momo = new MomoPayment();
        processor.processPayment(momo, 750000);

        // kiểm tra LSP
        PaymentMethod test = new CreditCardPayment();
        processor.processPayment(test, 200000);

        // thay bằng momo vẫn chạy đúng
        test = new MomoPayment();
        processor.processPayment(test, 200000);
    }
}