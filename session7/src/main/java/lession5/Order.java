package lession5;

import java.util.List;

public class Order {

    private String id;
    private Customer customer;
    private List<OrderItem> items;
    private double total;

    public Order(String id, Customer customer, List<OrderItem> items) {
        this.id = id;
        this.customer = customer;
        this.items = items;

        total = items.stream()
                .mapToDouble(OrderItem::getTotal)
                .sum();
    }

    public double getTotal() { return total; }
    public String getId() { return id; }
    public Customer getCustomer() { return customer; }
}