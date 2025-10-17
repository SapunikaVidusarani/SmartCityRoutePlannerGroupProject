package smartcity;

public class Edge {
    private final int toId;
    private final double distance;

    public Edge(int toId, double distance) {
        this.toId = toId;
        this.distance = distance;
    }

    public int getToId() { return toId; }
    public double getDistance() { return distance; }

    @Override
    public String toString() {
        return "-> " + toId + " (" + distance + ")";
    }
}