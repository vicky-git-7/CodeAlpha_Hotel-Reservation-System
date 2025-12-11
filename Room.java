public class Room {
    private final String id;
    private final String type;
    private final double ratePerNight;

    public Room(String id, String type, double ratePerNight) {
        this.id = id;
        this.type = type;
        this.ratePerNight = ratePerNight;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public double getRatePerNight() { return ratePerNight; }

    @Override
    public String toString() {
        return id + " (" + type + ") - ₹" + ratePerNight + "/night";
    }
}
