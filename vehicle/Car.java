package vehicle;

public class Car extends Vehicle {

    public Car(int vehicleId, String vehicleName,
               double rentPerDay, String availability) {

        super(vehicleId, vehicleName, "Car",
              rentPerDay, availability);
    }

    @Override
    public double calculateRent(int days) {

        return getRentPerDay() * days * 1.10;
    }
}
