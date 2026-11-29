package vehicle;

public class Main {

    public static void main(String[] args) {

        VehicleDAO dao = new VehicleDAO();

        // Creating child class objects
        Car car = new Car(
            101, "Toyota", 2000, "Available"
        );

        Bike bike = new Bike(
            102, "Royal Enfield", 1000, "Available"
        );

        Truck truck = new Truck(
            103, "Tata Truck", 5000, "Available"
        );

        // Insert vehicles
        dao.insertVehicle(car);
        dao.insertVehicle(bike);
        dao.insertVehicle(truck);

        // Display available vehicles
        dao.displayAvailableVehicles();

        // Search vehicle using ID
        dao.searchVehicle(101);

        // Update availability when rented
        dao.updateAvailability(101, "Rented");

        // Display available vehicles again
        dao.displayAvailableVehicles();

        // Runtime Polymorphism
        Vehicle[] vehicles = {car, bike, truck};

        int days = 3;

        System.out.println("\n--- RENTAL CHARGES ---");

        for (Vehicle v : vehicles) {

            System.out.println("Vehicle: " +
                v.getVehicleName());

            System.out.println("Vehicle Type: " +
                v.getVehicleType());

            System.out.println("Rent Per Day: " +
                v.getRentPerDay());

            System.out.println("Total Rent for " +
                days + " days: " +
                v.calculateRent(days));

            System.out.println("----------------------");
        }

        dao.closeConnection();
    }
}
