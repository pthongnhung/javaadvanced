package lession4;

class Order {

    private String id;
    private String customer;

    public Order(String id, String customer) {
        this.id = id;
        this.customer = customer;
    }

    public String getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

}
