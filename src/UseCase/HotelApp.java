package UseCase;

public class HotelApp {
	public static void main(String[] args) { 
		HotelRoom r1 = new HotelRoom(601, "Deluxe", 3500); 
		r1.displayRoom(); 
		r1.bookRoom(); 
		r1.displayRoom(); 
		r1.cancelBooking(); 
		r1.displayRoom(); 
		}
}
