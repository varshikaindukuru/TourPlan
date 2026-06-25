package graph;

import java.util.*;

public class Dijkstra {

    public static int shortestPath(
            Graph g,
            String src,
            String dest) {

        if (!g.adj.containsKey(src)
                || !g.adj.containsKey(dest)) {
            return -1;
        }

        Map<String, Integer> dist =
                new HashMap<>();

        for (String node :
                g.adj.keySet()) {

            dist.put(node,
                    Integer.MAX_VALUE);
        }

        dist.put(src, 0);

        PriorityQueue<String> pq =
                new PriorityQueue<>(
                        Comparator.comparingInt(
                                dist::get));

        pq.add(src);

        while (!pq.isEmpty()) {

            String node = pq.poll();

            for (Graph.Edge edge :
                    g.adj.get(node)) {

                int newDist =
                        dist.get(node)
                                + edge.cost;

                if (newDist
                        < dist.get(edge.dest)) {

                    dist.put(
                            edge.dest,
                            newDist);

                    pq.add(
                            edge.dest);
                }
            }
        }

        return dist.getOrDefault(
                dest,
                -1);
    }
}