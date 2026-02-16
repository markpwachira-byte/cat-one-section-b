
class Car extends Vehicle {
    String fuelType;

    
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);  // Call parent constructor
        this.fuelType = fuelType;
    }

    
    @Override
    public void displayDetails() {
        super.displayDetails();  // Call parent method
        System.out.println("Fuel Type: " + fuelType);
    }
}
