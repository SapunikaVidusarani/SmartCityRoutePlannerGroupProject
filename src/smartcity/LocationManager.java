package smartcity;

import java.util.*;

public class LocationManager {
    private final Map<Integer, Location> locationMap = new HashMap<>();
    private final AVLTree avl = new AVLTree();
    private int nextId = 1;

    public synchronized Location addLocation(String name) {
        Location loc = new Location(nextId++, name);
        locationMap.put(loc.getId(), loc);
        avl.insert(loc);
        return loc;
    }

    public synchronized boolean removeLocationById(int id) {
        Location loc = locationMap.remove(id);
        if (loc == null) return false;
        avl.delete(loc);
        return true;
    }

    public synchronized Location findById(int id) { return locationMap.get(id); }
    public synchronized Location findByName(String name) {
        for (Location l : locationMap.values()) if (l.getName().equalsIgnoreCase(name)) return l;
        return null;
    }

    public Map<Integer, Location> getLocationMap() { return Collections.unmodifiableMap(locationMap); }
    public List<Location> getLocationsInOrder() { return avl.inOrder(); }
}