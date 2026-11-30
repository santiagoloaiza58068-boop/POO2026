package domain;

public class Boat extends TransportService {

    private double baseFare;
    private double distance;
    private double ratePerKm;
    private double boardingCharge;

    public Boat(String id, double baseFare, double distance, double ratePerKm, double boardingCharge) {
        super(id);
        setBaseFare(baseFare);
        setDistance(distance);
        setRatePerKm(ratePerKm);
        setBoardingCharge(boardingCharge);
    }

    public double getBaseFare() { return baseFare; }
    public void setBaseFare(double baseFare) { this.baseFare = requireNonNegative(baseFare, "base fare"); }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = requireNonNegative(distance, "distance"); }

    public double getRatePerKm() { return ratePerKm; }
    public void setRatePerKm(double ratePerKm) { this.ratePerKm = requireNonNegative(ratePerKm, "rate per km"); }

    public double getBoardingCharge() { return boardingCharge; }
    public void setBoardingCharge(double boardingCharge) {
        this.boardingCharge = requireNonNegative(boardingCharge, "boarding charge");
    }

    @Override
    public double calculateFare() {
        return baseFare + distance * ratePerKm + boardingCharge;
    }

    @Override
    public String toString() {
        return String.format("%s | Base fare: %.2f | Distance: %.2f km | Rate/km: %.2f | Boarding: %.2f | Fare: %.2f",
                super.toString(), baseFare, distance, ratePerKm, boardingCharge, calculateFare());
    }
}
