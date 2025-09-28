public class Main {
    public static void main(String[] args) {
        CarRentalSystem rentalSystem = new CarRentalSystem();

        Car car1 = new Car("001", "BMW", "F30", 200.0);
        Car car2 = new Car("007", "BMW", "F31", 230.0);
        Car car3 = new Car("007", "BMW", "F34", 250.0);
        rentalSystem.addCar(car1);
        rentalSystem.addCar(car2);
        rentalSystem.addCar(car3);

        rentalSystem.menu();
    }
}