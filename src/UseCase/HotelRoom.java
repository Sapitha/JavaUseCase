package UseCase;

public class HotelRoom {
	private int roomNo; 
	private String type; 
	private double pricePerNight; 
	private boolean isBooked; 
	public HotelRoom(int roomNo, String type, double pricePerNight) { 
		this.roomNo = roomNo; 
		this.type = type; 
		this.pricePerNight = pricePerNight; 
		this.isBooked = false; } 
	public void bookRoom() { 
		if (!isBooked) { isBooked = true; 
		System.out.println("Room " + roomNo + " booked successfully."); 
		} else { 
			System.out.println("Room " + roomNo + " is already booked."); 
			} 
		} 
	public void cancelBooking() { 
		if (isBooked) { 
			isBooked = false; 
			System.out.println("Booking cancelled for room " + roomNo); 
			} else { 
				System.out.println("Room " + roomNo + " was not booked.");
				} 
		} 
	public void displayRoom() { 
		System.out.println("Room No: " + roomNo); 
		System.out.println("Type: " + type); 
		System.out.println("Price per Night: " + pricePerNight); 
	System.out.println("Booked: " + isBooked);
	}
}
