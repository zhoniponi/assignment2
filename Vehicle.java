package assignmentI.assignment2;

public abstract class Vehicle {
    private String brand;
    protected int year;

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo(){
        System.out.println(brand+" "+year);

    }
    public Vehicle(String brand,int year){
        this.brand=brand;
        this.year=year;

    }
    private Driver driver;
    public void setDriver(Driver driver){
        this.driver=driver;
    }
    public String getBrand(){
        return brand;
    }
    int getYear(){
        return year;
    }
    public Driver getDriver() {
        return driver;
    }



}
