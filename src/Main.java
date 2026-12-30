public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Volodia", "KZ2312323");
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2020, false);
        Truck truck = new Truck("Volvo", 2019, 18.5, 3);

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};
        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i] == null) {
                continue;
            }
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
            vehicles[i].displayDriver();
            System.out.println("=======================");
        }
    }
}