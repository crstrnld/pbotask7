import java.util.ArrayList;
import java.util.List;

// Generic repository class
public class OrderRepository<ID, PRICE extends Number> {
    private List<Order<ID, PRICE>> orders = new ArrayList<>();

    public void addOrder(Order<ID, PRICE> order) {
        orders.add(order);
    }

    public List<Order<ID, PRICE>> getOrders() {
        return orders;
    }

    // Generic method to calculate total price
    public static <ID, PRICE extends Number> double calculateTotal(List<Order<ID, PRICE>> orders) {
        double total = 0.0;
        for (Order<ID, PRICE> order : orders) {
            total += order.getPrice().doubleValue();
        }
        return total;
    }

    // Generic method to find most expensive order
    public static <ID, PRICE extends Number> Order<ID, PRICE> findMostExpensive(List<Order<ID, PRICE>> orders) {
        if (orders.isEmpty()) return null;
        Order<ID, PRICE> maxOrder = orders.get(0);
        for (Order<ID, PRICE> order : orders) {
            if (order.getPrice().doubleValue() > maxOrder.getPrice().doubleValue()) {
                maxOrder = order;
            }
        }
        return maxOrder;
    }
}
