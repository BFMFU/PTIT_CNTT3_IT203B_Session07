package bai3.payment;

import bai3.interfaces.CODPayable;

public class CODPayment implements CODPayable    {

	@Override
	public void processCOD(double amount) {
		System.out.println("Xử lý thanh toán COD: " + (long)amount + " - Thành công");
	}

	@Override
	public void pay(double amount) {
		processCOD(amount);
	}
}