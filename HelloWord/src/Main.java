public class Main {
    public static void main(String[] args) {
        Flight flight = new Flight();

        flight.addPassenger("ipit");
        flight.addPassenger("pipit");
        flight.addPassenger("piti");

        flight.displayPassengers();

        flight.removePassenger("piti");

        flight.displayPassengers();
    }
}