package bai3.interfaces;

public interface CardPayable extends PaymentMethod {
	void processCreditCard(double amount);
}