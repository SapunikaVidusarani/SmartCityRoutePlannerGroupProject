package smartcity;

import java.util.Objects;

public class Location implements Comparable<Location> {
    private final int id;
    private final String name;

    public Location(int id, String name) {
        this.id = id;
        this.name = name.trim();
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return id + ": " + name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Location)) return false;
        Location loc = (Location) o;
        return id == loc.id && name.equalsIgnoreCase(loc.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name.toLowerCase());
    }

    @Override
    public int compareTo(Location o) {
        int cmp = this.name.compareToIgnoreCase(o.name);
        if (cmp != 0) return cmp;
        return Integer.compare(this.id, o.id);
    }
}