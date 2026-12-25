package assignmentI.assignment2;

public class Motorcycle extends Vehicle{
    private boolean hasSidecar;
    @Override
    public void startEngine(){
        System.out.println("Motorcycle engine started");
    }
    @Override
    public void stopEngine() {
        System.out.println("Motorcycle engine stopped");
    }
    public Motorcycle(String brand, int year, boolean hasSidecar){
        super(brand,year);
        this.hasSidecar=hasSidecar;

    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Has sidecar: "+hasSidecar);
    }
}
