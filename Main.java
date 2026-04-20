public class Main {
    public static void main(String[] args) {
        // Food orders with Integer ID and Double price
        OrderRepository<Integer, Double> foodRepo = new OrderRepository<>();
        foodRepo.addOrder(new Order<>(1, "Burger", 5.5));
        foodRepo.addOrder(new Order<>(2, "Pizza", 8.0));
        foodRepo.addOrder(new Order<>(3, "Coffee", 3.2));

        System.out.println("Food Orders:");
        foodRepo.getOrders().forEach(System.out::println);
        System.out.println("Total Food Price: " + OrderRepository.calculateTotal(foodRepo.getOrders()));
        System.out.println("Most Expensive Food: " + OrderRepository.findMostExpensive(foodRepo.getOrders()));

        System.out.println("------------------------------------------------");

        // Electronics orders with String ID and Integer price
        OrderRepository<String, Integer> electronicsRepo = new OrderRepository<>();
        electronicsRepo.addOrder(new Order<>("E101", "Headphones", 250));
        electronicsRepo.addOrder(new Order<>("E102", "Keyboard", 120));
        electronicsRepo.addOrder(new Order<>("E103", "Monitor", 800));

        System.out.println("Electronics Orders:");
        electronicsRepo.getOrders().forEach(System.out::println);
        System.out.println("Total Electronics Price: " + OrderRepository.calculateTotal(electronicsRepo.getOrders()));
        System.out.println("Most Expensive Electronics: " + OrderRepository.findMostExpensive(electronicsRepo.getOrders()));
    }
}
