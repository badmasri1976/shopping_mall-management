package project;
import java.util.*;

public class mall {
	

	class Mall {
	    int mallId;
	    String name;
	    String location;
	    List<Store> stores = new ArrayList<>();

	    Mall(int mallId, String name, String location) {
	        this.mallId = mallId;
	        this.name = name;
	        this.location = location;
	    }

	    void addStore(Store store) {
	        stores.add(store);
	    }
	}

	class Store {
	    int storeId;
	    String name;
	    String category;
	    List<Product> products = new ArrayList<>();

	    Store(int storeId, String name, String category) {
	        this.storeId = storeId;
	        this.name = name;
	        this.category = category;
	    }

	    void addProduct(Product p) {
	        products.add(p);
	    }
	}

	class Product {
	    int productId;
	    String name;
	    double price;

	    Product(int productId, String name, double price) {
	        this.productId = productId;
	        this.name = name;
	        this.price = price;
	    }
	}

	class Customer {
	    int customerId;
	    String name;

	    Customer(int customerId, String name) {
	        this.customerId = customerId;
	        this.name = name;
	    }
	}

	class Order {
	    int orderId;
	    Customer customer;
	    Store store;
	    List<Product> products = new ArrayList<>();
	    double totalAmount = 0;

	    Order(int orderId, Customer customer, Store store) {
	        this.orderId = orderId;
	        this.customer = customer;
	        this.store = store;
	    }

	    void addProduct(Product p) {
	        products.add(p);
	        totalAmount += p.price;
	    }

	    void displayOrder() {
	        System.out.println("\n===== Order Details =====");
	        System.out.println("Order ID: " + orderId);
	        System.out.println("Customer: " + customer.name);
	        System.out.println("Store: " + store.name);
	        System.out.println("Products:");
	        for (Product p : products) {
	            System.out.println(" - " + p.name + " ($" + p.price + ")");
	        }
	        System.out.println("Total Amount: $" + totalAmount);
	    }
	}

	class Payment {
	    int paymentId;
	    String mode;
	    double amount;

	    Payment(int paymentId, String mode, double amount) {
	        this.paymentId = paymentId;
	        this.mode = mode;
	        this.amount = amount;
	    }

	    void displayPayment() {
	        System.out.println("\n===== Payment Details =====");
	        System.out.println("Payment ID: " + paymentId);
	        System.out.println("Mode: " + mode);
	        System.out.println("Amount Paid: $" + amount);
	    }
	}
}
	