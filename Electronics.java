package java1;

public class Electronics extends Product{
	private int warrantyMonths;
    private double gstRate;

    public Electronics(
    		int id,
    		String name, 
    		double basePrice,
    		int stockQty, 
    		int warrantyMonths, 
    		double gstRate) {
        super(id, name, basePrice, stockQty);
        this.warrantyMonths = warrantyMonths;
        this.gstRate = gstRate;
    }

    @Override
    public double finalPrice() {
        return basePrice + (basePrice * gstRate / 100);
    }

    @Override
    public String toString() {
        return super.toString() + " | Warranty: " + warrantyMonths + " months | GST: " + gstRate + "%";
    }
}
