package java1;

public class Product {
	protected int id;
    protected String name;
    protected double basePrice;
    protected int stockQty;

    public Product(int id, String name, double basePrice, int stockQty) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.stockQty = stockQty;
    }

    public void addStock(int qty) {
        this.stockQty += qty;
    }

    public void reduceStock(int qty) {
        if (qty <= stockQty) {
            this.stockQty -= qty;
        } else {
            System.out.println("Not enough stock for " + name);
        }
    }

    public double priceAfterDiscount(double percent) {
        return basePrice - (basePrice * percent / 100);
    }

    public double priceAfterDiscount(String couponCode) {
        if (couponCode.equalsIgnoreCase("SAVE10")) {
            return priceAfterDiscount(10);
        } else if (couponCode.equalsIgnoreCase("SAVE20")) {
            return priceAfterDiscount(20);
        }
        return basePrice;
    }

    public double finalPrice() {
        return basePrice;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getStockQty() { return stockQty; }
    public double getBasePrice() { return basePrice; }

    @Override
    public String toString() {
        return id + " | " + name + " | Price: " + basePrice + " | Stock: " + stockQty;
    }
}
