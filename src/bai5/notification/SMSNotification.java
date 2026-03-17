package bai5.notification;

public class SMSNotification implements NotificationService {

	@Override
	public void send(String message) {
		System.out.println("Đã gửi SMS");
	}
}