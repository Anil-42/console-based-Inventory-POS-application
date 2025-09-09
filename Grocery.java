package java1;

public class Grocery extends Product{
	 private String expiryDate;
	    private String unitType; 

	    public Grocery(
	    		int id,
	    		String name, 
	    		double basePrice, 
	    		int stockQty, 
	    		String expiryDate, 
	    		String unitType) {
	        super(id, name, basePrice, stockQty);
	        this.expiryDate = expiryDate;
	        this.unitType = unitType;
	    }

	    @Override
	    public double finalPrice() {
	        return basePrice * 0.95;
	    }

	    @Override
	    public String toString() {
	        return super.toString() + " | Expiry: " + expiryDate + " | Unit: " + unitType;
	    }
}
