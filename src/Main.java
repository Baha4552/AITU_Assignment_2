public class Main {
    public static void main(String[] args) {
        Driver d1 = new Driver("John Doe", "XY12345");
        Driver d2 = new Driver("Jane Smith", "ZW67890");

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2019, 18.5, 3);

        car.setDriver(d1);
        moto.setDriver(d2);
        truck.setDriver(d1);

        Vehicle[] vehicles = {car, moto, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            if (v.driver != null) {
                v.driver.displayDriverInfo();
            }
            v.stopEngine();
            System.out.println();
        }
    }
}
