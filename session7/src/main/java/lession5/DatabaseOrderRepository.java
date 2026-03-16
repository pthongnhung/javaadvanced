package lession5;

import java.util.ArrayList;
import java.util.List;

class DatabaseOrderRepository implements OrderRepository {

    private List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Lưu vào Database: " + order.getId());
    }

    public List<Order> findAll() {
        return orders;
    }
}