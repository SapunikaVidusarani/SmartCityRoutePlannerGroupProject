package smartcity;

import java.util.*;

public class Main {
    private static final Graph graph = new Graph();
    private static final LocationManager lm = new LocationManager();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seedSample();
        while (true) {
            showMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addLocationUI(); break;
                case 2: removeLocationUI(); break;
                case 3: addRoadUI(); break;
                case 4: removeRoadUI(); break;
                case 5: displayConnectionsUI(); break;
                case 6: displayLocationsUI(); break;
                case 7: traversalUI(); break;
                case 8: System.out.println("Exiting. Goodbye!"); sc.close(); return;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void seedSample() {
        Location a = lm.addLocation("Town Hall");
        Location b = lm.addLocation("Central Park");
        Location c = lm.addLocation("University");
        Location d = lm.addLocation("Hospital");
        graph.addEdge(a.getId(), b.getId(), 1.5, true);
        graph.addEdge(b.getId(), c.getId(), 2.0, true);
        graph.addEdge(c.getId(), d.getId(), 3.2, true);
        graph.addEdge(a.getId(), d.getId(), 4.5, false);
    }

    private static void showMenu() {
        System.out.println("\n--- Smart City Route Planner ---");
        System.out.println("1. Add a new location");
        System.out.println("2. Remove a location");
        System.out.println("3. Add a road between locations");
        System.out.println("4. Remove a road");
        System.out.println("5. Display all connections");
        System.out.println("6. Display all locations (AVL tree order)");
        System.out.println("7. Traversals (BFS/DFS)");
        System.out.println("8. Exit");
    }

    private static void addLocationUI() {
        String name = readNonEmptyString("Enter location name: ");
        Location loc = lm.addLocation(name);
        graph.addVertex(loc.getId());
        System.out.println("Added: " + loc);
    }

    private static void removeLocationUI() {
        int id = readInt("Enter location id to remove: ");
        if (!lm.getLocationMap().containsKey(id)) { System.out.println("No such location id."); return; }
        graph.removeVertex(id);
        lm.removeLocationById(id);
        System.out.println("Removed location with id " + id);
    }

    private static void addRoadUI() {
        dumpLocations();
        int from = readInt("Enter from location id: ");
        int to = readInt("Enter to location id: ");
        if (!lm.getLocationMap().containsKey(from) || !lm.getLocationMap().containsKey(to)) {
            System.out.println("Invalid ids."); return;
        }
        double dist = readDouble("Enter distance (km): ");
        boolean undirected = readYesNo("Is this road two-way? (y/n): ");
        graph.addEdge(from, to, dist, undirected);
        System.out.println("Road added.");
    }

    private static void removeRoadUI() {
        dumpLocations();
        int from = readInt("Enter from location id: ");
        int to = readInt("Enter to location id: ");
        boolean undirected = readYesNo("Was this road two-way? (y/n): ");
        graph.removeEdge(from, to, undirected);
        System.out.println("Road removed (if existed).");
    }

    private static void displayConnectionsUI() { graph.displayAllConnections(lm.getLocationMap()); }

    private static void displayLocationsUI() {
        List<Location> ordered = lm.getLocationsInOrder();
        System.out.println("--- Locations (in-order AVL) ---");
        for (Location l : ordered) System.out.println(l);
    }

    private static void traversalUI() {
        dumpLocations();
        int start = readInt("Enter start location id for traversal: ");
        if (!lm.getLocationMap().containsKey(start)) { System.out.println("Invalid start id."); return; }
        System.out.println("1. BFS\n2. DFS");
        int t = readInt("Choose traversal: ");
        if (t == 1) {
            System.out.println("BFS order:");
            for (Integer id : graph.bfs(start)) System.out.println(lm.findById(id));
        } else if (t == 2) {
            System.out.println("DFS order:");
            for (Integer id : graph.dfs(start)) System.out.println(lm.findById(id));
        } else System.out.println("Invalid traversal.");
    }

    private static void dumpLocations() {
        for (Map.Entry<Integer, Location> e : lm.getLocationMap().entrySet())
            System.out.println(e.getKey() + " : " + e.getValue().getName());
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try { return Integer.parseInt(line.trim()); }
            catch (Exception ex) { System.out.println("Please type a valid integer."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try { return Double.parseDouble(line.trim()); }
            catch (Exception ex) { System.out.println("Please type a valid number."); }
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim().toLowerCase();
            if (line.equals("y") || line.equals("yes")) return true;
            if (line.equals("n") || line.equals("no")) return false;
            System.out.println("Please answer y or n.");
        }
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            if (line != null && !line.trim().isEmpty()) return line.trim();
            System.out.println("Input cannot be empty.");
        }
    }
}