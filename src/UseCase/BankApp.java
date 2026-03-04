package UseCase;

public class BankApp {
    public static void main(String[] args) {
    	
	       BankingSystem acc1 = new BankingSystem(102, "Sapitha", "Vellore", 10000);
	        
	        acc1.displayAccount();
	        
	        acc1.deposit(2000);
	        acc1.withdraw(1500);
	        
	        acc1.displayAccount();
	    }
}
