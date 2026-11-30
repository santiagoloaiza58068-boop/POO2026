package domain;

public class Taxi extends TransportService {

    private double baseFare;
    private double distance;
    private double ratePerKm;

    public Taxi(String id, double baseFare, double distance, double ratePerKm) {
        super(id);
        setBaseFare(baseFare);
        setDistance(distance);
        setRatePerKm(ratePerKm);
    }

    public double getBaseFare() { return baseFare; }
    public void setBaseFare(double baseFare) { this.baseFare = requireNonNegative(baseFare, "base fare"); }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = requireNonNegative(distance, "distance"); }

    public double getRatePerKm() { return ratePerKm; }
    public void setRatePerKm(double ratePerKm) { this.ratePerKm = requireNonNegative(ratePerKm, "rate per km"); }

    @Override
    public double calculateFare() {
        return baseFare + distance * ratePerKm;
    }

    @Override
    public String toString() {
        return String.format("%s | Base fare: %.2f | Distance: %.2f km | Rate/km: %.2f | Fare: %.2f",
                super.toString(), baseFare, distance, ratePerKm, calculateFare());
    }
}
