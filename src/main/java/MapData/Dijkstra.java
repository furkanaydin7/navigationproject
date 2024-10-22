package MapData;

import java.util.*;

public class Dijkstra {

    /**
     * Wir verwenden eine innere Klasse "Path", da unsere Pfade nicht nur eine Liste besuchter Knoten enthalten,
     * sondern auch einen heuristischen Wert: Wie nah ist der letzte Knoten am endgültigen Ziel?
     */
    private record Path(ArrayList<String> nodes, double cost) {};

    // Listen für Knoten und Verbindungen
    private static Map<String, ArrayList<MapData.Destination>> adjList;
    private static Map<String, MapData.GPS> nodeList;

    public static void main(String[] args) {
        MapData data = null;
        try {
            data = new MapData();
        } catch (Exception e) {
            System.out.println("Error reading map data");
        }
        adjList = data.getAdjacencyList();
        nodeList = data.getNodes();

        long startTime = System.nanoTime(); // Start Zeit
        List<String> path = dijkstra("Basel/Petersgraben/2", "Lausanne1d"); // Pfad: Start - Ziel (manuell zu ändern)
        long endTime = System.nanoTime(); // End Zeit

        // Berechnung der Runtime
        long duration = (endTime - startTime);
        System.out.println("Dauer: " + duration + " Nanosekunden");
        printPath(path);
    }

    // Methode zum Ausgeben des Pfades
    private static void printPath(List<String> path) {
        System.out.print("Final solution: ");
        for (String node : path) System.out.printf("%s ", node);
        System.out.println();
    }

    /**
     * Methode zur Implementierung des Dijkstra-Algorithmus
     * @param start - Der Startknoten
     * @param end - Der Zielknoten
     * @return Liste der Knoten, die den optimalen Pfad vom Start zum Ziel darstellen
     */
    private static List<String> dijkstra(String start, String end) {
        PriorityQueue<Path> openPaths = new PriorityQueue<>(Comparator.comparingDouble(Path::cost));
        Set<String> visitedNodes = new HashSet<>();
        openPaths.add(new Path(new ArrayList<>(List.of(start)), 0.0));

        while (!openPaths.isEmpty()) {
            Path currentPath = openPaths.poll();
            String currentNode = currentPath.nodes.get(currentPath.nodes.size() - 1);

            if (visitedNodes.contains(currentNode)) {
                continue;
            }

            if (currentNode.equals(end)) {
                return currentPath.nodes;
            }

            visitedNodes.add(currentNode);

            ArrayList<MapData.Destination> neighbors = adjList.get(currentNode);
            for (MapData.Destination neighbor : neighbors) {
                if (!visitedNodes.contains(neighbor.node())) {
                    ArrayList<String> newPathNodes = new ArrayList<>(currentPath.nodes);
                    newPathNodes.add(neighbor.node());
                    double newCost = currentPath.cost + neighbor.distance();
                    openPaths.add(new Path(newPathNodes, newCost));
                }
            }
        }

        return Collections.emptyList(); // Return empty if no path found
    }
}
