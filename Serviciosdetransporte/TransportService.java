package domain;

public abstract class TransportService {

    private String id;

    public TransportService(String id) {
        setId(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("The id cannot be empty.");
        }
        this.id = id.trim();
    }

    /** Each subclass defines how its fare is computed. */
    public abstract double calculateFare();

    /** Name of the service type (Taxi, Bus, ...). */
    public String getType() {
        return getClass().getSimpleName();
    }

    protected static double requireNonNegative(double value, String name) {
        if (value < 0 || Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("The " + name + " cannot be negative.");
        }
        return value;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Type: %s", id, getType());
    }
}
