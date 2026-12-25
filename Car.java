package assignmentI.assignment2;

public class Car extends Vehicle {
    private int doors;
    private String fuelType;
    @Override
    public void startEngine(){
        System.out.println("Car engine started");
    }
    @Override
    public void stopEngine(){
        System.out.println("Car engine stopped");

    }
    public Car(String brand,int year, int doors, String fuelType){
        super(brand,year);
        this.doors=doors;
        this.fuelType=fuelType;

    }
    @Override
    public void displayInfo(){
        System.out.println(getBrand()+", "+getYear()+", "+doors+" doors, "+fuelType);

    }
}