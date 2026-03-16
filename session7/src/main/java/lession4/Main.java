package lession4;

public class Main {

    public static void main(String[] args) {

        // dependency
        OrderRepository repo = new FileOrderRepository();
        NotificationService notify = new EmailService();

        // inject dependency
        OrderService orderService = new OrderService(repo, notify);

        Order order1 = new Order("ORD001", "Nguyen Van A");

        orderService.createOrder(order1);

        System.out.println("----- Thay implementation -----");

        // thay implementation khác
        repo = new DatabaseOrderRepository();
        notify = new SMSNotification();

        OrderService orderService2 = new OrderService(repo, notify);

        Order order2 = new Order("ORD002", "Tran Thi B");

        orderService2.createOrder(order2);

    }

}