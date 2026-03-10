public class Reservation {

    private Passenger passenger;
    private Flight flight;

    public Reservation(Passenger passenger, Flight flight) {
        this.passenger = passenger;
        this.flight = flight;
    }

    public void confirmReservation() {
        if(flight.getSeatsAvailable() > 0) {
            flight.bookSeat();
            System.out.println("Reservation Confirmed!");
            passenger.displayPassenger();
            flight.displayFlight();
        } else {
            System.out.println("No seats available.");
        }
    }
}