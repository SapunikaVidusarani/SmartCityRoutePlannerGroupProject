package smartcity;

import java.util.*;

public class Graph {
    private final Map<Integer, List<Edge>> adj = new HashMap<>();

    public void addVertex(int id) {
        adj.putIfAbsent(id, new ArrayList<>());
    }

    public void removeVertex(int id) {
        adj.remove(id);
        for (List<Edge> edges : adj.values()) {
            edges.removeIf(e -> e.getToId() == id);
        }
    }

    public void addEdge(int fromId, int toId, double distance, boolean undirected) {
        addVertex(fromId);
        addVertex(toId);
        adj.get(fromId).add(new Edge(toId, distance));
        if (undirected) adj.get(toId).add(new Edge(fromId, distance));
    }

    public void removeEdge(int fromId, int toId, boolean undirected) {
        if (adj.containsKey(fromId)) adj.get(fromId).removeIf(e -> e.getToId() == toId);
        if (undirected && adj.containsKey(toId)) adj.get(toId).removeIf(e -> e.getToId() == fromId);
    }

    public List<Edge> getNeighbors(int id) {
        return adj.getOrDefault(id, Collections.emptyList());
    }

    public Map<Integer, List<Edge>> getAdjacencyList() {
        return Collections.unmodifiableMap(adj);
    }

    public void displayAllConnections(Map<Integer, Location> locationMap) {
        System.out.println("--- All connections ---");
        for (Map.Entry<Integer, List<Edge>> entry : adj.entrySet()) {
            Integer from = entry.getKey();
            Location fromLoc = locationMap.get(from);
            if (fromLoc == null) continue;
            System.out.print(fromLoc + " : ");
            List<Edge> edges = entry.getValue();
            if (edges.isEmpty()) {
                System.out.println("No roads");
                continue;
            }
            List<String> out = new ArrayList<>();
            for (Edge e : edges) {
                Location to = locationMap.get(e.getToId());
                if (to != null) out.add(to.getId() + "(" + to.getName() + "):" + e.getDistance());
                else out.add(String.valueOf(e.getToId()));
            }
            System.out.println(String.join(" , ", out));
        }
    }

    public List<Integer> bfs(int startId) {
        List<Integer> visitedOrder = new ArrayList<>();
        if (!adj.containsKey(startId)) return visitedOrder;
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        q.add(startId); visited.add(startId);
        while (!q.isEmpty()) {
            int cur = q.poll();
            visitedOrder.add(cur);
            for (Edge e : adj.getOrDefault(cur, Collections.emptyList())) {
                if (!visited.contains(e.getToId())) { visited.add(e.getToId()); q.add(e.getToId()); }
            }
        }
        return visitedOrder;
    }

    public List<Integer> dfs(int startId) {
        List<Integer> visitedOrder = new ArrayList<>();
        if (!adj.containsKey(startId)) return visitedOrder;
        Stack<Integer> stack = new Stack<>();
        Set<Integer> visited = new HashSet<>();
        stack.push(startId);
        while (!stack.isEmpty()) {
            int cur = stack.pop();
            if (visited.contains(cur)) continue;
            visited.add(cur);
            visitedOrder.add(cur);
            for (Edge e : adj.getOrDefault(cur, Collections.emptyList())) {
                if (!visited.contains(e.getToId())) stack.push(e.getToId());
            }
        }
        return visitedOrder;
    }
}