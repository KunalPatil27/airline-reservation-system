import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Flight flight1 = new Flight(101, "Delhi", "Mumbai", 5);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Passenger ID:");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Passenger Name:");
        String name = scanner.nextLine();

        Passenger passenger = new Passenger(id, name);

        Reservation reservation = new Reservation(passenger, flight1);

        reservation.confirmReservation();
    }
}