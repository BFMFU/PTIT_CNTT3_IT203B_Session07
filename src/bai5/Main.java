package bai5;

import bai5.classes.Customer;
import bai5.classes.Order;
import bai5.classes.OrderItem;
import bai5.classes.Product;
import bai5.discount.DiscountStrategy;
import bai5.discount.PercentageDiscount;
import bai5.notification.EmailNotification;
import bai5.notification.NotificationService;
import bai5.payment.CreditCardPayment;
import bai5.payment.PaymentMethod;
import bai5.repository.FileOrderRepository;
import bai5.repository.OrderRepository;
import bai5.service.OrderService;

import java.util.*;

public class Main {

	static List<Product> products = new ArrayList<>();
	static List<Customer> customers = new ArrayList<>();

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		OrderRepository repo = new FileOrderRepository();
		NotificationService notify = new EmailNotification();

		OrderService service = new OrderService(repo, notify);

		while (true) {

			System.out.println("""
                    1. Thêm sản phẩm
                    2. Thêm khách hàng
                    3. Tạo đơn hàng
                    4. Xem đơn hàng
                    5. Tính doanh thu
                    0. Thoát
                    """);

			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

				case 1 -> {

					System.out.print("Mã: ");
					String id = sc.nextLine();

					System.out.print("Tên: ");
					String name = sc.nextLine();

					System.out.print("Giá: ");
					double price = Double.parseDouble(sc.nextLine());

					System.out.print("Danh mục: ");
					String cate = sc.nextLine();

					products.add(new Product(id, name, price, cate));

					System.out.println("Đã thêm sản phẩm " + id);
				}

				case 2 -> {

					System.out.print("Tên: ");
					String name = sc.nextLine();

					System.out.print("Email: ");
					String email = sc.nextLine();

					System.out.print("ĐT: ");
					String phone = sc.nextLine();

					customers.add(new Customer(name, email, phone));

					System.out.println("Đã thêm khách hàng");
				}

				case 3 -> {

					Customer c = customers.get(0);

					Order order = new Order("ORD001", c);

					Product p = products.get(0);

					order.addItem(new OrderItem(p, 1));

					DiscountStrategy discount = new PercentageDiscount(10);

					PaymentMethod payment = new CreditCardPayment();

					service.processOrder(order, discount, payment);
				}

				case 4 -> {

					repo.findAll().forEach(o ->
							                       System.out.println(o.getId() + " - " +
									                                          o.getCustomer().getName() +
									                                          " - " + o.getTotal()));
				}

				case 5 -> {

					double revenue = repo.findAll()
							                 .stream()
							                 .mapToDouble(Order::getTotal)
							                 .sum();

					System.out.println("Tổng doanh thu: " + revenue);
				}

				case 0 -> {
					return;
				}
			}
		}
	}
}