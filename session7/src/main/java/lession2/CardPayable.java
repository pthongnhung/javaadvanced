package lession2;

interface CardPayable extends PaymentMethod {

    void processCreditCard(double amount);  // thanh toán bằng thẻ
}
