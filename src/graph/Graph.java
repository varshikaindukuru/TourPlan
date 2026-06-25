package graph;

import java.util.*;

public class Graph {

    public Map<String, List<Edge>> adj =
            new HashMap<>();

    public static class Edge {

        public String dest;
        public int cost;

        public Edge(String dest,
                    int cost) {
            this.dest = dest;
            this.cost = cost;
        }
    }

    public void addEdge(String src,
                        String dest,
                        int cost) {

        adj.putIfAbsent(src,
                new ArrayList<>());

        adj.putIfAbsent(dest,
                new ArrayList<>());

        adj.get(src)
                .add(new Edge(dest,
                        cost));

        // Bidirectional Road
        adj.get(dest)
                .add(new Edge(src,
                        cost));
    }
}