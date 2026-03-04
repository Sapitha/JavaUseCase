package UseCase;

public class Emain {
		   public static void main(String[] args) {
		       ShoppingCart cart = new ShoppingCart();
		       Ecomm p1 = new Ecomm(101, "Laptop", 15000);
		       Ecomm p2 = new Ecomm(102, "Keyword", 2000);
		       cart.addProduct(p1, 1);
		       cart.addProduct(p2, 2);
		       cart.addProduct(p1, 1); 
		       System.out.println("Cart Items:");
		       cart.displayCart();
		       System.out.println("Total Price: ₹" + cart.calculateTotal());
		   }
		}

