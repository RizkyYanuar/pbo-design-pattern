package CreationalPattern.FactoryMethodPattern;

interface Vehicle {
    void drive();
}

class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Mobil sedang berjalan.");
    }
}

class Motorcycle implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Motor sedang berjalan.");
    }
}

abstract class VehicleFactory {
    public abstract Vehicle createVehicle();

    public void operateVehicle() {
        Vehicle vehicle = createVehicle();
        vehicle.drive();
    }
}

class CarFactory extends VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        return new Car();
    }
}

class MotorcycleFactory extends VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        return new Motorcycle();
    }
}

public class Main {
    public static void main(String[] args) {
        VehicleFactory factory;

        factory = new CarFactory();
        factory.operateVehicle();

        factory = new MotorcycleFactory();
        factory.operateVehicle();
    }
}