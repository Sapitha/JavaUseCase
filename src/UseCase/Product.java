package UseCase;

public class Product {
	private int productId; 
	private String name; 
	private double price; 
	private int stock; 
	public Product(int productId, String name, double price, int stock) 
	{ 
		this.productId = productId; 
		this.name = name; 
		this.price = price; 
		this.stock = stock; 
		} 
	public void purchase(int quantity) { 
		if (quantity > 0 && quantity <= stock) { 
			stock -= quantity; 
			System.out.println("Purchased " + quantity + " of " + name); 
			} else 
			{ System.out.println("Invalid quantity or insufficient stock."); 
			} 
		} 
	public void restock(int quantity) {
		stock += quantity; 
		System.out.println("Restocked " + quantity + " of " + name); 
		} 
	public void displayProduct() {
		System.out.println("Product ID: " + productId); 
		System.out.println("Name: " + name); 
		System.out.println("Price: " + price); 
	System.out.println("Stock: " + stock); 
	}
}
