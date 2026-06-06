public class AutoShowroom {
    private static int totalCars = 0;
    private static int totalChoppers = 0;

    private Car[] car = new Car[2];
    private Chopper[] chopper = new Chopper[2];

    public void addItem(ShowroomItem item) {
        if (item instanceof Car) { 
            if (totalCars < car.length) {
                car[totalCars++] = (Car) item;
            } else {
                System.out.println("Car array is full!");
            }
            
            
        } else if (item instanceof Chopper) { 
            if (totalChoppers < chopper.length) {
                chopper[totalChoppers++] = (Chopper) item;
            } else {
                System.out.println("Chopper array is full!");
            }
        } 
        
        else {
            System.out.println("Invalid item type!");
        }
    }

    
    public void listItems() {
        System.out.println("Cars in the showroom:");
        for (Car car : car) {
            if (car != null) System.out.println(car.getItemDetails());
        }

        
        System.out.println("Choppers in the showroom:");
        for (Chopper chopper : chopper) {
            if (chopper != null) System.out.println(chopper.getItemDetails());
        }
    }
}