
public class Chopper implements ShowroomItem {
	
	private String brand;
	private String model;
	private String displacement;
	private boolean available;
	
	
	public Chopper (String brand, String displacement, boolean available) {
	     this.brand = brand;
	     this.displacement = displacement;
	     this.available = available;
	}
	
	
	
	@Override
	public String getItemDetails() {
		return "Chopper : " + brand +" "+ displacement + " - Available: " + available;
	}

	@Override
	public boolean isAvailable() {
		return available;
	}
	

}
