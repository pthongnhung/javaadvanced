package lession2;



interface CODPayable extends PaymentMethod {
    void processCOD(double amount);
}