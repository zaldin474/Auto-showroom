
public class Car implements ShowroomItem {
	
	private String brand;
	private String model;
	private String fuel;
	private boolean available;
	
	public Car(String brand, String model, boolean available) {
	     this.brand = brand;
	     this.model = model;
	     this.available = available;
	}
	@Override
	public String getItemDetails() {
		return "Car : " + brand + " " + model + " "+ fuel + " - Available: " + available;
		
	}
	
	@Override
	public boolean isAvailable() {
		
		return available;
	}
	

}
