package bai3.payment;

import bai3.interfaces.EWalletPayable;

public class MomoPayment implements EWalletPayable {

	@Override
	public void processMomo(double amount) {
		System.out.println("Xử lý thanh toán MoMo: " + (long)amount + " - Thành công");
	}

	@Override
	public void pay(double amount) {
		processMomo(amount);
	}
}