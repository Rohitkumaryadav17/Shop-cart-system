import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

// Product class
class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotalPrice() {
        return price * quantity;
    }
}

// Base Customer class
class Customer {
    String name;
    ArrayList<Product> cart;

    Customer(String name) {
        this.name = name;
        this.cart = new ArrayList<>();
    }

    void addProduct(Product p) {
        cart.add(p);
    }

    // Method overloading - total without tax
    double calculateTotal() {
        double total = 0;
        for (Product p : cart) {
            total += p.getTotalPrice();
        }
        return total;
    }

    // Method overloading - total with tax
    double calculateTotal(double taxPercent) {
        double total = calculateTotal();
        return total + (total * taxPercent / 100);
    }

    void saveOrderToFile() {
        try {
            FileWriter writer = new FileWriter("order_" + name + ".txt");
            writer.write("Customer Name: " + name + "\n");
            writer.write("Items Purchased:\n");
            for (Product p : cart) {
                writer.write(p.name + " - Qty: " + p.quantity + " - Price: " + p.getTotalPrice() + "\n");
            }
            writer.write("Total Bill: " + calculateTotal() + "\n");
            writer.close();
            System.out.println("Order details saved to file successfully.");
        } catch (IOException e) {
            System.out.println("Error saving order: " + e.getMessage());
        }
    }
}

// Derived Class using Inheritance
class PremiumCustomer extends Customer {
    double discountPercent;

    PremiumCustomer(String name, double discountPercent) {
        super(name);
        this.discountPercent = discountPercent;
    }

    // Override total calculation with discount
    @Override
    double calculateTotal() {
        double total = super.calculateTotal();
        return total - (total * discountPercent / 100);
    }
}

// Main Class
public class Project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Are you a premium customer? (yes/no): ");
        String type = sc.nextLine();

        Customer customer;
        if (type.equalsIgnoreCase("yes")) {
            customer = new PremiumCustomer(name, 10); // 10% discount
        } else {
            customer = new Customer(name);
        }

        // Add products
        while (true) {
            System.out.print("Enter product name: ");
            String pname = sc.nextLine();
            System.out.print("Enter price: ");
            double price = sc.nextDouble();
            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();
            sc.nextLine(); // consume newline

            customer.addProduct(new Product(pname, price, qty));

            System.out.print("Add more items? (yes/no): ");
            String more = sc.nextLine();
            if (more.equalsIgnoreCase("no")) break;
        }

        System.out.print("Apply tax percentage (e.g., 5): ");
        double tax = sc.nextDouble();

        double totalWithTax = customer.calculateTotal(tax);
        System.out.println("\nTotal Bill (with tax): " + totalWithTax);

        // Save order
        customer.saveOrderToFile();
    }
}
