package bai6.notification;

public class EmailNotification implements NotificationService {

	@Override
	public void send(String message) {
		System.out.println("Gửi email xác nhận");
	}
}