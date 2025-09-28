interface Car {
    void drive();
}

class ElectricCar implements Car {

    @Override
    public void drive() {
        System.out.println("Electric car is driving");
    }
}

class PetrolCar implements Car {
    @Override
    public void drive() {
        System.out.println("Petrol car is driving");
    }
}

class CarFactory {
    
    public static Car createCar (String carType) {
        switch (carType) {
            case "ELECTRIC":
                return new ElectricCar();
            case "PETROL":
                return new PetrolCar();
            default:
                throw new IllegalArgumentException("Invalid car type: " + carType);
        }
    }
}

public class FactoryDemo {
    public static void main (String [] args) {
        Car car1 = CarFactory.createCar("ELECTRIC");
        Car car2 = CarFactory.createCar("PETROL");

        car1.drive();
        car2.drive();
        
    }
}