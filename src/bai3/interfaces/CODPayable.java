package bai3.interfaces;

public interface CODPayable extends PaymentMethod {
	void processCOD(double amount);
}