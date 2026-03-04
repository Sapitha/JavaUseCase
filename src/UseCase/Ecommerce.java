package UseCase;


public class Ecommerce {
	public static void main(String[] args) { 
		Product p1 = new Product(501, "Laptop", 55000, 10); 
		p1.displayProduct(); 
		p1.purchase(2);
		p1.displayProduct(); 
		p1.restock(5); 
		p1.displayProduct(); 
		}
}
