package domain;

public class Bus extends TransportService {

    private double farePerPassenger;
    private int passengers;

    public Bus(String id, double farePerPassenger, int passengers) {
        super(id);
        setFarePerPassenger(farePerPassenger);
        setPassengers(passengers);
    }

    public double getFarePerPassenger() { return farePerPassenger; }
    public void setFarePerPassenger(double farePerPassenger) {
        this.farePerPassenger = requireNonNegative(farePerPassenger, "fare per passenger");
    }

    public int getPassengers() { return passengers; }
    public void setPassengers(int passengers) {
        if (passengers <= 0) {
            throw new IllegalArgumentException("The number of passengers must be greater than zero.");
        }
        this.passengers = passengers;
    }

    @Override
    public double calculateFare() {
        return farePerPassenger * passengers;
    }

    @Override
    public String toString() {
        return String.format("%s | Fare/passenger: %.2f | Passengers: %d | Fare: %.2f",
                super.toString(), farePerPassenger, passengers, calculateFare());
    }
}
