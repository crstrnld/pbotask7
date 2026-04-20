// Generic Order class
public class Order<ID, PRICE extends Number> {
    private ID id;
    private String name;
    private PRICE price;

    public Order(ID id, String name, PRICE price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public ID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public PRICE getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
