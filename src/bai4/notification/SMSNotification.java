package bai4.notification;

import bai4.service.NotificationService;

public class SMSNotification implements NotificationService {

	@Override
	public void send(String message, String recipient) {
		System.out.println("Gửi SMS: " + message);
	}
}