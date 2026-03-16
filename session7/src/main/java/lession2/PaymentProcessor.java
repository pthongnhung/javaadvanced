package lession2;

class PaymentProcessor {

    public void processPayment(PaymentMethod method, double amount) {

        // kiểm tra kiểu thanh toán
        if (method instanceof CODPayable) {

            ((CODPayable) method).processCOD(amount);

        } else if (method instanceof CardPayable) {

            ((CardPayable) method).processCreditCard(amount);

        } else if (method instanceof EWalletPayable) {

            ((EWalletPayable) method).processMomo(amount);
        }
    }
}