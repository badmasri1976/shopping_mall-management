package project;
	class Store {
	    int storeId;
	    String name;
	    String category;
	    int floor;
	    int rent;
	    int listOfProducts;
	    int listOfEmp;
	   	    Store(int storeId, String name, String category,int floor,int rent,int listOfProducts,int listOfEmp) {
	        this.storeId = storeId;
	        this.name = name;
	        this.category = category;
	        this.floor=floor;
	        this.rent=rent;
	        this.listOfProducts=listOfProducts;
	        this.listOfEmp=listOfEmp;
	    }
	}
	class Product {
	    int productId;
	    String name;
	    double price;
	    int stockQty;

	    Product(int productId, String name, double price,int stockQty) {
	        this.productId = productId;
	        this.name = name;
	        this.price = price;
	        this.stockQty=stockQty;
	    }
	}
	class Customer {
	    int customerId;
	    String name;
	    String address;
	    int phno;
	    String mailID;

	    Customer(int customerId, String name,String address,int phno,String mailID) {
	        this.customerId = customerId;
	        this.name = name;
	        this.address=address;
	        this.phno=phno;
	        this.mailID=mailID;
	    }
	}
	class Emp {
	    int EmpId;
	    String name;
	    String address;
	    int phno;
	    String mailID;

	    Emp(int EmpId, String name,String address,int phno,String mailID) {
	        this.EmpId = EmpId;
	        this.name = name;
	        this.address=address;
	        this.phno=phno;
	        this.mailID=mailID;
	    }
	}
		public class mall2 {
	    public static void main(String[] args) {

	        Store s1 = new Store(101, "Best Electronics", "Electronics", 1, 50000, 2, 3);
	        Store s2 = new Store(102, "Trendy Fashion", "Clothing", 2, 30000, 3, 2);

	        Product p1 = new Product(201, "Laptop", 75000, 10);
	        Product p2 = new Product(202, "Smartphone", 30000, 25);
	        Product p3 = new Product(301, "T-Shirt", 1200, 50);
	        Product p4 = new Product(302, "Jeans", 2500, 40);

	        Customer c1 = new Customer(501, "Rahul Sharma", "Delhi", 987654321, "rahul@mail.com");
	        Customer c2 = new Customer(502, "Anita Verma", "Mumbai", 912345678, "anita@mail.com");

	        Emp e1 = new Emp(701, "Amit Kumar", "Delhi", 900111222, "amit@mall.com");
	        Emp e2 = new Emp(702, "Sunita Singh", "Delhi", 911223344, "sunita@mall.com");

	        System.out.println("=========== STORES ===========");
	        System.out.printf("%-5s %-20s %-15s %-5s %-10s %-10s %-10s\n", 
	                "ID", "Name", "Category", "Floor", "Rent", "Products", "Employees");
	        
	        System.out.printf("%-5d %-20s %-15s %-5d %-10d %-10d %-10d\n", 
	                s1.storeId, s1.name, s1.category, s1.floor, s1.rent, s1.listOfProducts, s1.listOfEmp);
	        System.out.printf("%-5d %-20s %-15s %-5d %-10d %-10d %-10d\n", 
	                s2.storeId, s2.name, s2.category, s2.floor, s2.rent, s2.listOfProducts, s2.listOfEmp);

	        
	        System.out.println("\n=========== PRODUCTS ===========");
	        System.out.printf("%-5s %-15s %-10s %-10s\n", "ID", "Name", "Price", "StockQty");
	        
	        System.out.printf("%-5d %-15s %-10.2f %-10d\n", p1.productId, p1.name, p1.price, p1.stockQty);
	        System.out.printf("%-5d %-15s %-10.2f %-10d\n", p2.productId, p2.name, p2.price, p2.stockQty);
	        System.out.printf("%-5d %-15s %-10.2f %-10d\n", p3.productId, p3.name, p3.price, p3.stockQty);
	        System.out.printf("%-5d %-15s %-10.2f %-10d\n", p4.productId, p4.name, p4.price, p4.stockQty);

	        
	        System.out.println("\n=========== CUSTOMERS ===========");
	        System.out.printf("%-5s %-15s %-15s %-12s %-20s\n", "ID", "Name", "Address", "Phone", "Email");
	        
	        System.out.printf("%-5d %-15s %-15s %-12d %-20s\n", c1.customerId, c1.name, c1.address, c1.phno, c1.mailID);
	        System.out.printf("%-5d %-15s %-15s %-12d %-20s\n", c2.customerId, c2.name, c2.address, c2.phno, c2.mailID);

	        
	        System.out.println("\n=========== EMPLOYEES ===========");
	        System.out.printf("%-5s %-15s %-15s %-12s %-20s\n", "ID", "Name", "Address", "Phone", "Email");
	        
	        System.out.printf("%-5d %-15s %-15s %-12d %-20s\n", e1.EmpId, e1.name, e1.address, e1.phno, e1.mailID);
	        System.out.printf("%-5d %-15s %-15s %-12d %-20s\n", e2.EmpId, e2.name, e2.address, e2.phno, e2.mailID);
	    }
	}
	
	

	


