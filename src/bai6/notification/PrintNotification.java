package bai6.notification;
public class PrintNotification implements NotificationService {

	@Override
	public void send(String message) {
		System.out.println("In hóa đơn giấy tại POS");
	}
}