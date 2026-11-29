import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderDAO dao = new OrderDAO();
        LinkedHashMap<Integer, Order> orders = dao.getAllOrders();
        LinkedList<Order> pendingOrders = new LinkedList<>();
        for (Order order : orders.values()) {
            if (order.getOrderStatus().equalsIgnoreCase("Pending")) pendingOrders.add(order);
        }

        int choice;
        do {
            System.out.println("\n===== ONLINE ORDER MANAGEMENT =====");
            System.out.println("1. Display all orders\n2. Display pending orders\n3. Process first pending order\n4. Add order\n5. Display remaining pending orders\n6. Reload orders from database\n7. Exit");
            System.out.print("Enter choice: ");
            choice = readInt(sc);
            switch (choice) {
                case 1:
                    if (orders.isEmpty()) System.out.println("No orders found.");
                    for (Order o : orders.values()) o.display();
                    break;
                case 2:
                case 5:
                    displayPending(pendingOrders);
                    break;
                case 3:
                    if (pendingOrders.isEmpty()) System.out.println("No pending orders.");
                    else {
                        Order first = pendingOrders.getFirst();
                        if (dao.updateStatus(first.getOrderId(), "Processed")) {
                            first.setOrderStatus("Processed");
                            pendingOrders.removeFirst();
                            System.out.println("Processed order:"); first.display();
                        } else System.out.println("Could not update order in database.");
                    }
                    break;
                case 4:
                    System.out.print("Order ID: "); int id = readInt(sc);
                    System.out.print("Customer name: "); String customer = sc.nextLine();
                    System.out.print("Product name: "); String product = sc.nextLine();
                    System.out.print("Total amount: "); double amount = readDouble(sc);
                    Order newOrder = new Order(id, customer, product, amount, "Pending");
                    if (dao.insertOrder(newOrder)) { orders.put(id, newOrder); pendingOrders.add(newOrder); System.out.println("Order added."); }
                    break;
                case 6:
                    orders = dao.getAllOrders(); pendingOrders.clear();
                    for (Order o : orders.values()) if (o.getOrderStatus().equalsIgnoreCase("Pending")) pendingOrders.add(o);
                    System.out.println("Orders reloaded.");
                    break;
                case 7: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 7);
        sc.close();
    }
    private static void displayPending(LinkedList<Order> list) {
        if (list.isEmpty()) System.out.println("No pending orders.");
        else for (Order o : list) o.display();
    }
    private static int readInt(Scanner sc) { while (!sc.hasNextInt()) { sc.next(); System.out.print("Enter a valid number: "); } int n=sc.nextInt(); sc.nextLine(); return n; }
    private static double readDouble(Scanner sc) { while (!sc.hasNextDouble()) { sc.next(); System.out.print("Enter a valid amount: "); } double n=sc.nextDouble(); sc.nextLine(); return n; }
}
