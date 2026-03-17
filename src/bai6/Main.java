package bai6;

import bai6.classes.Customer;
import bai6.classes.Order;
import bai6.classes.OrderItem;
import bai6.classes.Product;
import bai6.factory.MobileFactory;
import bai6.factory.POSFactory;
import bai6.factory.SalesChannelFactory;
import bai6.factory.WebsiteFactory;
import bai6.service.OrderService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	static List<Product> products = new ArrayList<>();
	static List<Customer> customers = new ArrayList<>();
	static List<Order> orders = new ArrayList<>();

	static SalesChannelFactory currentFactory = null;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int choice;

		do {

			System.out.println("""
                    ===============================
                    MULTI-CHANNEL SALES SYSTEM
                    ===============================
                    1. Chọn kênh bán hàng
                    2. Thêm sản phẩm
                    3. Thêm khách hàng
                    4. Tạo đơn hàng
                    5. Xem danh sách đơn hàng
                    6. Tính tổng doanh thu
                    0. Thoát
                    """);

			System.out.print("Chọn: ");
			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

				case 1 -> chooseChannel(sc);

				case 2 -> addProduct(sc);

				case 3 -> addCustomer(sc);

				case 4 -> createOrder(sc);

				case 5 -> showOrders();

				case 6 -> calculateRevenue();

				case 0 -> System.out.println("Thoát chương trình...");

				default -> System.out.println("Lựa chọn không hợp lệ");
			}

		} while (choice != 0);
	}

	static void chooseChannel(Scanner sc) {

		System.out.println("""
                Chọn kênh bán:
                1. Website
                2. Mobile App
                3. Store POS
                """);

		int c = Integer.parseInt(sc.nextLine());

		switch (c) {

			case 1 -> {
				currentFactory = new WebsiteFactory();
				System.out.println("Bạn đã chọn kênh Website");
			}

			case 2 -> {
				currentFactory = new MobileFactory();
				System.out.println("Bạn đã chọn kênh Mobile App");
			}

			case 3 -> {
				currentFactory = new POSFactory();
				System.out.println("Bạn đã chọn kênh POS Store");
			}

			default -> System.out.println("Không hợp lệ");
		}
	}

	static void addProduct(Scanner sc) {

		System.out.print("Mã: ");
		String id = sc.nextLine();

		System.out.print("Tên: ");
		String name = sc.nextLine();

		System.out.print("Giá: ");
		double price = Double.parseDouble(sc.nextLine());

		System.out.print("Danh mục: ");
		String category = sc.nextLine();

		products.add(new Product(id, name, price, category));

		System.out.println("Đã thêm sản phẩm " + id);
	}

	static void addCustomer(Scanner sc) {

		System.out.print("Tên: ");
		String name = sc.nextLine();

		System.out.print("Email: ");
		String email = sc.nextLine();

		System.out.print("Điện thoại: ");
		String phone = sc.nextLine();

		customers.add(new Customer(name, email, phone));

		System.out.println("Đã thêm khách hàng");
	}

	static void createOrder(Scanner sc) {

		if (currentFactory == null) {
			System.out.println("Hãy chọn kênh bán trước!");
			return;
		}

		if (products.isEmpty() || customers.isEmpty()) {
			System.out.println("Cần có sản phẩm và khách hàng trước");
			return;
		}

		Customer customer = customers.get(0);

		Order order = new Order("ORD" + (orders.size() + 1), customer);

		System.out.println("Danh sách sản phẩm:");

		for (int i = 0; i < products.size(); i++) {

			Product p = products.get(i);

			System.out.println(i + ". " + p.getName() + " - " + p.getPrice());
		}

		System.out.print("Chọn sản phẩm: ");
		int index = Integer.parseInt(sc.nextLine());

		Product product = products.get(index);

		System.out.print("Số lượng: ");
		int quantity = Integer.parseInt(sc.nextLine());

		order.addItem(new OrderItem(product, quantity));

		OrderService service = new OrderService(currentFactory);

		service.processOrder(order);

		orders.add(order);

		System.out.println("Đã tạo đơn hàng " + order.getId());
	}

	static void showOrders() {

		if (orders.isEmpty()) {
			System.out.println("Chưa có đơn hàng");
			return;
		}

		System.out.println("Danh sách đơn hàng:");

		for (Order o : orders) {

			System.out.println(
					o.getId() +
							" - " +
							o.getCustomer().getName() +
							" - " +
							o.getTotal()
			);
		}
	}


	static void calculateRevenue() {

		double total = 0;

		for (Order o : orders) {
			total += o.getTotal();
		}

		System.out.println("Tổng doanh thu: " + total);
	}
}