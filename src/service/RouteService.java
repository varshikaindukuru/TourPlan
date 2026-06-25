package service;

import graph.Dijkstra;
import graph.Graph;

public class RouteService {

    private static String normalize(
            String city) {

        city = city.toLowerCase();

        switch (city) {

            case "hyd":
            case "hyderabad":
                return "Hyderabad";

            case "goa":
                return "Goa";

            case "vizag":
            case "visakhapatnam":
                return "Visakhapatnam";

            case "blr":
            case "bangalore":
            case "bengaluru":
                return "Bengaluru";

            case "chennai":
                return "Chennai";

            case "mumbai":
                return "Mumbai";

            case "delhi":
                return "Delhi";

            case "ooty":
                return "Ooty";

            default:
                return city;
        }
    }

    public static void showRoute(
            String src,
            String dest) {

        src = normalize(src);
        dest = normalize(dest);

        Graph g = new Graph();

        g.addEdge(
                "Hyderabad",
                "Bengaluru",
                350);

        g.addEdge(
                "Bengaluru",
                "Goa",
                430);

        g.addEdge(
                "Hyderabad",
                "Visakhapatnam",
                620);

        g.addEdge(
                "Visakhapatnam",
                "Chennai",
                800);

        g.addEdge(
                "Chennai",
                "Bengaluru",
                350);

        g.addEdge(
                "Mumbai",
                "Goa",
                590);

        g.addEdge(
                "Delhi",
                "Mumbai",
                1400);

        g.addEdge(
                "Bengaluru",
                "Ooty",
                270);

        int distance =
                Dijkstra.shortestPath(
                        g,
                        src,
                        dest);

        if (distance == -1) {

            System.out.println(
                    "\nInvalid destination entered.");

            return;
        }

        System.out.println(
                "\nShortest Route");

        System.out.println(
                src + " -> " + dest);

        System.out.println(
                "Distance : "
                        + distance
                        + " KM");

        System.out.println(
                "Estimated Cost : Rs."
                        + (distance * 5));

        System.out.println(
                "Travel Time : "
                        + (distance / 70)
                        + " Hours");
    }
}