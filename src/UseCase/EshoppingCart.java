package UseCase;
import java.util.*;
class ShoppingCart {
	List<Ecomm> productList = new ArrayList<>(); 
	Map<Ecomm, Integer> cartMap = new HashMap<>(); 
	void addProduct(Ecomm p, int quantity) { 
		productList.add(p); 
		cartMap.put(p, cartMap.getOrDefault(p, 0) + quantity); 
		} 
	double calculateTotal() { 
		double total = 0; 
		for (Ecomm p : cartMap.keySet()) { 
			total += p.getPrice() * cartMap.get(p); 
			} 
		return total; 
		} 
	void displayCart() { 
		for (Ecomm p : cartMap.keySet()) { 
			System.out.println(p.getName() + "  Qty: " + cartMap.get(p) + "  Price: " + p.getPrice()); 
			} 
		}
}
