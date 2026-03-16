package lession5;
class InvoiceGenerator {

    public void printInvoice(Order order,
                             double discount,
                             double finalAmount) {

        System.out.println("=== HÓA ĐƠN ===");

        System.out.println("Khách: " +
                order.getCustomer().getName());

        System.out.println("Tổng tiền: " + order.getTotal());

        System.out.println("Giảm giá: " + discount);

        System.out.println("Cần thanh toán: " + finalAmount);
    }
}
