package lession5;

class OrderService {

    private OrderRepository repository;
    private NotificationService notification;

    public OrderService(OrderRepository repository,
                        NotificationService notification) {

        this.repository = repository;
        this.notification = notification;
    }

    public void createOrder(Order order,
                            DiscountStrategy discount,
                            PaymentMethod payment) {

        double total = order.getTotal();

        double discountValue = discount.applyDiscount(total);

        double finalAmount = total - discountValue;

        payment.pay(finalAmount);

        repository.save(order);

        notification.send("Đơn hàng thành công",
                order.getCustomer().getEmail());

    }
}