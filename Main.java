package assignmentI.assignment2;
public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2022, true);
        Truck truck = new Truck("Volvo", 2019, 12.5, 3);
        Driver driver1 = new Driver("Ayan", "KZ123");
        Driver driver2 = new Driver("Mira", "KZ456");

        car.setDriver(driver1);
        truck.setDriver(driver1);
        motorcycle.setDriver(driver2);
        Vehicle[] vehicles = {car, motorcycle, truck};


        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();

            if (vehicle.getDriver() != null) {
                vehicle.getDriver().displayDriverInfo();
            }

            vehicle.stopEngine();
        }
    }
}