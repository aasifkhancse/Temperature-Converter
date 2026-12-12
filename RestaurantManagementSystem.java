
import java.util.*;

class Food {
	int id;
	String name;
	double price;

	Food(int id, String name, double price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}
}

class OrderItem {
	Food food;
	int quantity;

	OrderItem(Food food, int quantity) {
		this.food = food;
		this.quantity = quantity;
	}

	double getAmount() {
		return food.price * quantity;
	}
}

class RestaurantManagementSystem {

	static Scanner sc = new Scanner(System.in);

	static ArrayList<Food> menu = new ArrayList<>();
	static ArrayList<OrderItem> orders = new ArrayList<>();

	// Food Menu
	static void showMenu() {

		System.out.println("\n========== FOOD MENU ==========");

		for (Food f : menu) {
			System.out.println(
			    f.id + ". " + f.name +
			    " - Rs." + f.price
			);
		}
	}

	// Add Food
	static void addFood() {

		System.out.print("Enter Food ID: ");
		int id = sc.nextInt();
		sc.nextLine();

		for (Food f : menu) {
			if (f.id == id) {
				System.out.println("Food ID already exists!");
				return;
			}
		}

		System.out.print("Enter Food Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Food Price: ");
		double price = sc.nextDouble();

		if (price <= 0) {
			System.out.println("Invalid price!");
			return;
		}

		menu.add(new Food(id, name, price));

		System.out.println("Food Added Successfully!");
	}

	// Place Order
	static void placeOrder() {

		showMenu();

		System.out.print("\nEnter Food ID: ");
		int id = sc.nextInt();

		Food selected = null;

		for (Food f : menu) {
			if (f.id == id) {
				selected = f;
				break;
			}
		}

		if (selected == null) {
			System.out.println("Food Not Found!");
			return;
		}

		System.out.print("Enter Quantity: ");
		int quantity = sc.nextInt();

		if (quantity <= 0) {
			System.out.println("Invalid Quantity!");
			return;
		}

		orders.add(new OrderItem(selected, quantity));

		System.out.println("Order Placed Successfully!");
	}

	// Show Orders
	static void showOrders() {

		System.out.println("\n========== YOUR ORDERS ==========");

		if (orders.isEmpty()) {
			System.out.println("No Orders Found!");
			return;
		}

		for (OrderItem item : orders) {

			System.out.println(
			    item.food.name +
			    " x " + item.quantity +
			    " = Rs." + item.getAmount()
			);
		}
	}

	// Billing
	static void generateBill() {

		if (orders.isEmpty()) {
			System.out.println("No Orders Available!");
			return;
		}

		double total = 0;

		System.out.println("\n========== CUSTOMER BILL ==========");

		System.out.printf("%-15s %-10s %-10s%n",
		                  "Food", "Quantity", "Amount");

		for (OrderItem item : orders) {

			double amount = item.getAmount();

			System.out.printf("%-15s %-10d Rs.%-10.2f%n",
			                  item.food.name,
			                  item.quantity,
			                  amount
			                 );

			total += amount;
		}

		double gst = total * 0.05;
		double finalAmount = total + gst;

		System.out.println("-----------------------------------");

		System.out.printf("Subtotal: Rs.%.2f%n", total);
		System.out.printf("GST (5%%): Rs.%.2f%n", gst);
		System.out.printf("Total Bill: Rs.%.2f%n", finalAmount);

		System.out.println("===================================");

		orders.clear();

		System.out.println("Bill Generated Successfully!");
	}

	// Main Method
	public static void main(String[] args) {

		menu.add(new Food(1, "Pizza", 250));
		menu.add(new Food(2, "Burger", 120));
		menu.add(new Food(3, "Biryani", 180));
		menu.add(new Food(4, "Sandwich", 100));
		menu.add(new Food(5, "Cold Drink", 50));

		while (true) {

			System.out.println("\n================================");
			System.out.println("  RESTAURANT MANAGEMENT SYSTEM");
			System.out.println("================================");

			System.out.println("1. Food Menu");
			System.out.println("2. Add Food");
			System.out.println("3. Place Order");
			System.out.println("4. Show Orders");
			System.out.println("5. Generate Bill");
			System.out.println("6. Exit");

			System.out.print("\nEnter Your Choice: ");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				showMenu();
				break;

			case 2:
				addFood();
				break;

			case 3:
				placeOrder();
				break;

			case 4:
				showOrders();
				break;

			case 5:
				generateBill();
				break;

			case 6:
				System.out.println("Thank You!");
				return;

			default:
				System.out.println("Invalid Choice!");
			}
		}
	}
}
