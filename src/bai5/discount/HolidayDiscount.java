package bai5.discount;

public class HolidayDiscount implements DiscountStrategy {

	@Override
	public double applyDiscount(double amount) {
		return amount * 0.2;
	}
}