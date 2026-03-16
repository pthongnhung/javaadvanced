package lession4;

class OrderService {

    private OrderRepository repository;
    private NotificationService notification;

    // dependency injection qua constructor
    public OrderService(OrderRepository repository,
                        NotificationService notification) {

        this.repository = repository;
        this.notification = notification;

    }

    public void createOrder(Order order) {

        repository.save(order);

        notification.send("Đơn hàng đã được tạo", order.getCustomer());

    }

}
