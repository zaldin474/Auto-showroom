
public class Main {

	public static void main(String[] args) {
		
        AutoShowroom showroom = new AutoShowroom();

		Car car1 = new Car ("Fiat","250MCT 250",true);
		Car car2 = new Car ("Fiat","250MCT 250",true);
		Chopper chop1 = new Chopper ("Mondial","250MCT 250",true);
		Chopper chop2 = new Chopper ("Harley Davidson"," Street 750 750",true);
		
		showroom.addItem(car1);
        showroom.addItem(car2);
        showroom.addItem(chop1);
        showroom.addItem(chop2);

        showroom.listItems();
    
	}

}