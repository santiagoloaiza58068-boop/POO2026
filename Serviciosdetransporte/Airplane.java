package domain;

public class Airplane extends TransportService {

    private double baseFare;
    private double baggageWeight;
    private double ratePerKg;

    public Airplane(String id, double baseFare, double baggageWeight, double ratePerKg) {
        super(id);
        setBaseFare(baseFare);
        setBaggageWeight(baggageWeight);
        setRatePerKg(ratePerKg);
    }

    public double getBaseFare() { return baseFare; }
    public void setBaseFare(double baseFare) { this.baseFare = requireNonNegative(baseFare, "base fare"); }

    public double getBaggageWeight() { return baggageWeight; }
    public void setBaggageWeight(double baggageWeight) {
        this.baggageWeight = requireNonNegative(baggageWeight, "baggage weight");
    }

    public double getRatePerKg() { return ratePerKg; }
    public void setRatePerKg(double ratePerKg) { this.ratePerKg = requireNonNegative(ratePerKg, "rate per kg"); }

    @Override
    public double calculateFare() {
        return baseFare + baggageWeight * ratePerKg;
    }

    @Override
    public String toString() {
        return String.format("%s | Base fare: %.2f | Baggage: %.2f kg | Rate/kg: %.2f | Fare: %.2f",
                super.toString(), baseFare, baggageWeight, ratePerKg, calculateFare());
    }
}
