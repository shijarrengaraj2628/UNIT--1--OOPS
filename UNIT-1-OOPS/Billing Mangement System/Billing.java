import java.util.*;

class Product {
    String name;
    int weight;
    int quantity;

    Product(String name, int weight, int quantity) {
        this.name = name;
        this.weight = weight;
        this.quantity = quantity;
    }
}

class BillingManagement {
    void displayBill(Product p) {
        System.out.println("Billing Product Details");
        System.out.println("Name:" + p.name);
        System.out.println("Weight:" + p.weight);
        System.out.println("Quantity:" + p.quantity);
    }
}

public class Main {
    public static void main(String[] args) {
        BillingManagement bm = new BillingManagement();
        Scanner s = new Scanner(System.in);

        System.out.print("Enter Product Name:");
        String name = s.nextLine();

        System.out.print("Enter Weight:");
        int weight = s.nextInt();

        System.out.print("Enter Quantity:");
        int quantity = s.nextInt();

        Product p1 = new Product(name, weight, quantity);
        bm.displayBill(p1);
    }
}