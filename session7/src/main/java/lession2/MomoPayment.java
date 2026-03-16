package lession2;

class MomoPayment implements EWalletPayable {

    @Override
    public void processMomo(double amount) {

        System.out.println("Xử lý thanh toán MoMo: "
                + amount + " - Thành công");
    }
}