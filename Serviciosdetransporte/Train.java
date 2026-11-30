package domain;

public class Train extends TransportService {

    private double distance;
    private double ratePerKm;
    private double fixedCharge;

    public Train(String id, double distance, double ratePerKm, double fixedCharge) {
        super(id);
        setDistance(distance);
        setRatePerKm(ratePerKm);
        setFixedCharge(fixedCharge);
    }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = requireNonNegative(distance, "distance"); }

    public double getRatePerKm() { return ratePerKm; }
    public void setRatePerKm(double ratePerKm) { this.ratePerKm = requireNonNegative(ratePerKm, "rate per km"); }

    public double getFixedCharge() { return fixedCharge; }
    public void setFixedCharge(double fixedCharge) { this.fixedCharge = requireNonNegative(fixedCharge, "fixed charge"); }

    @Override
    public double calculateFare() {
        return distance * ratePerKm + fixedCharge;
    }

    @Override
    public String toString() {
        return String.format("%s | Distance: %.2f km | Rate/km: %.2f | Fixed charge: %.2f | Fare: %.2f",
                super.toString(), distance, ratePerKm, fixedCharge, calculateFare());
    }
}
