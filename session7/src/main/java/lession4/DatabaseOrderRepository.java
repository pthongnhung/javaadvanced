package lession4;

import java.util.ArrayList;
import java.util.List;

class DatabaseOrderRepository implements OrderRepository {

    private List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {

        orders.add(order);

        System.out.println("Lưu đơn hàng vào Database: " + order.getId());

    }

    @Override
    public List<Order> findAll() {

        return orders;

    }

}